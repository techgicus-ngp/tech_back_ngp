package com.nagpurproperty.NagpurProperty.Service;


import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.DepartmentResponse;
import com.nagpurproperty.NagpurProperty.DTO.TaskDto.*;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskCreatorType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Exception.UnauthorizedException;
import com.nagpurproperty.NagpurProperty.Mapper.EmployeeRegisterMapper;
import com.nagpurproperty.NagpurProperty.Repository.*;
import com.nagpurproperty.NagpurProperty.quartz.TaskQuartzSchedulerService;
import org.quartz.SchedulerException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    private TaskRepository taskRepository;
    private TaskAssignmentRepository taskAssignmentRepository;
    private DepartmentRepository departmentRepository;
    private EmployeeRegisterRepository employeeRegisterRepository;
    private HeadRepository headRepository;
   private TaskNotificationService taskNotificationService;
   private EmployeeRegisterMapper employeeRegisterMapper;
   private TaskAssignmentDelayHistoryRepository taskAssignmentDelayHistoryRepository;
   private TaskQuartzSchedulerService taskQuartzSchedulerService;


    private static final Logger logger = LoggerFactory.getLogger(TaskService.class);


    @Autowired
    public TaskService(TaskRepository taskRepository, TaskAssignmentRepository taskAssignmentRepository, DepartmentRepository departmentRepository, EmployeeRegisterRepository employeeRegisterRepository, HeadRepository headRepository, TaskNotificationService taskNotificationService, EmployeeRegisterMapper employeeRegisterMapper, TaskAssignmentDelayHistoryRepository taskAssignmentDelayHistoryRepository, TaskQuartzSchedulerService taskQuartzSchedulerService) {
        this.taskRepository = taskRepository;
        this.taskAssignmentRepository = taskAssignmentRepository;
        this.departmentRepository = departmentRepository;
        this.employeeRegisterRepository = employeeRegisterRepository;
        this.headRepository = headRepository;
        this.taskNotificationService = taskNotificationService;
        this.employeeRegisterMapper = employeeRegisterMapper;
        this.taskAssignmentDelayHistoryRepository = taskAssignmentDelayHistoryRepository;
        this.taskQuartzSchedulerService = taskQuartzSchedulerService;
    }


    @Transactional
    public TaskResponse createAndAssignTask(TaskRequest taskRequest,String currentUserRole,Long currentUserId) {

        Department department = departmentRepository.findById(taskRequest.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department with id : " + taskRequest.getDepartmentId() + " is not found"));

        Task task = new Task();
        task.setTaskName(taskRequest.getTaskName());
        task.setTaskDescription(taskRequest.getTaskDescription());
        task.setTaskPriority(taskRequest.getPriority());
        task.setDueDate(taskRequest.getDueDate());
        task.setCreatorId(currentUserId);
        task.setDepartment(department);
        task.setCreatedAt(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")));
        task.setDueTime(taskRequest.getDueTime());

        List<TaskAssignment> assignments = new ArrayList<>();

        for (AssigneeInfo assigneeInfo : taskRequest.getAssignees()) {
            // Validate allowed assignee types based on role
            if (currentUserRole.equals("ROLE_Admin")) {
                task.setTaskCreatorType(TaskCreatorType.ADMIN);
                if (assigneeInfo.getAssigneeType() == AssigneeType.EMPLOYEE) {
                    logger.info("AssigneeId "+assigneeInfo.getAssigneeId());
                    employeeRegisterRepository.findById(assigneeInfo.getAssigneeId())
                            .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + assigneeInfo.getAssigneeId()));
                } else if (assigneeInfo.getAssigneeType() == AssigneeType.HEAD) {
                    headRepository.findById(assigneeInfo.getAssigneeId())
                            .orElseThrow(() -> new ResourceNotFoundException("Head not found with ID: " + assigneeInfo.getAssigneeId()));
                } else {
                    throw new ResourceNotFoundException("Invalid assignee type for admin");
                }

            } else if (currentUserRole.equals("ROLE_Head")) {
                task.setTaskCreatorType(TaskCreatorType.HEAD);
                if (assigneeInfo.getAssigneeType() != AssigneeType.EMPLOYEE) {
                    throw new UnauthorizedException("Heads can only assign tasks to employees");
                }

                employeeRegisterRepository.findById(assigneeInfo.getAssigneeId())
                        .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + assigneeInfo.getAssigneeId()));

            }else if (currentUserRole.equals("ROLE_SuperAdmin")) {
                task.setTaskCreatorType(TaskCreatorType.SUPERADMIN);
                if (assigneeInfo.getAssigneeType() == AssigneeType.EMPLOYEE) {
                    logger.info("AssigneeId "+assigneeInfo.getAssigneeId());
                    employeeRegisterRepository.findById(assigneeInfo.getAssigneeId())
                            .orElseThrow(() -> new ResourceNotFoundException("Employee not found with ID: " + assigneeInfo.getAssigneeId()));
                } else if (assigneeInfo.getAssigneeType() == AssigneeType.HEAD) {
                    headRepository.findById(assigneeInfo.getAssigneeId())
                            .orElseThrow(() -> new ResourceNotFoundException("Head not found with ID: " + assigneeInfo.getAssigneeId()));
                } else {
                    throw new ResourceNotFoundException("Invalid assignee type for admin");
                }

            }

            else {
                throw new UnauthorizedException("Access denied");
            }

            TaskAssignment assignment = new TaskAssignment();
            assignment.setAssignedId(assigneeInfo.getAssigneeId());
            assignment.setAssigneeType(assigneeInfo.getAssigneeType());
            assignment.setAssignedDate(LocalDate.now());
            assignment.setStatus(TaskStatus.PENDING);
            assignment.setTask(task);

            assignments.add(assignment);
        }

        task.setAssignments(assignments);
        Task savedTask = taskRepository.save(task);

        //Get task assignment for notification
        for (TaskAssignment taskAssignment : savedTask.getAssignments()){

            String title = "New Task Assigned";
            String body = "You have been assigned the task : "+taskAssignment.getTask().getTaskName()+
                    ".Plaese complete it by "+taskAssignment.getTask().getDueDate()+" "+taskAssignment.getTask().getDueTime();



                // IST timezone
                ZoneId istZone = ZoneId.of("Asia/Kolkata");

// Current date & time in IST
                ZonedDateTime nowIST = ZonedDateTime.now(istZone);

                // send notification to assigned that task assigned to you.
                taskNotificationService.sendNotificationToUser(taskAssignment.getAssignedId(),
                        taskAssignment.getAssigneeType().toString(),title,body,nowIST.toLocalDateTime(),taskAssignment.getTask().getTaskId());

                String assignedName = "";

                if (taskAssignment.getAssigneeType().equals(AssigneeType.HEAD)){
                    Head head = headRepository.findById(taskAssignment.getAssignedId())
                            .orElseThrow(()-> new ResourceNotFoundException("Head not found with id : "+taskAssignment.getTaskAssignmentId()));

                    assignedName = head.getName();
                }

                if (taskAssignment.getAssigneeType().equals(AssigneeType.EMPLOYEE)){
                    EmployeeRegister employeeRegister = employeeRegisterRepository.findById(taskAssignment.getAssignedId())
                            .orElseThrow(()-> new ResourceNotFoundException("Employee not found with id "+taskAssignment.getTaskAssignmentId()));

                    assignedName = employeeRegister.getEmployeeName();
                }

                try {

                    // this is help to scheduled the quart task
                    // quart task is sheduled for task for due date deadline notification.
                    taskQuartzSchedulerService.scheduleTaskDeadline(
                            savedTask.getTaskId(),
                            savedTask.getTaskName(),
                            assignedName,
                            savedTask.getDueDate(),
                            savedTask.getDueTime(),
                            savedTask.getCreatorId(),
                            savedTask.getTaskCreatorType().toString(),
                            taskAssignment.getAssignedId(),
                            taskAssignment.getAssigneeType().toString()
                    );
                }catch (SchedulerException e) {
                   // throw new RuntimeException(e);
                    logger.error("Failed to schedule deadline for Task ID {} to Assignee ID {}",
                            savedTask.getTaskId(), taskAssignment.getAssignedId(), e);
                }



        }

        DepartmentResponse departmentResponse = new DepartmentResponse(department.getDepartmentId(),department.getDepartmentName());

        TaskResponse taskResponse = new TaskResponse();
        taskResponse.setTaskId(savedTask.getTaskId());
        taskResponse.setTaskName(savedTask.getTaskName());
        taskResponse.setPriority(savedTask.getTaskPriority());
        taskResponse.setDueDate(savedTask.getDueDate());
        taskResponse.setTaskDescription(savedTask.getTaskDescription());
        taskResponse.setDepartment(departmentResponse);
        taskResponse.setDueTime(savedTask.getDueTime());


        return taskResponse;
    }



    public List<TaskResponse> getCreatedTasks(Long currentUserId,String currentUserRole,String status){

        TaskCreatorType taskCreatorType = TaskCreatorType.valueOf(currentUserRole.toUpperCase());

        //  List<Task> tasks = taskRepository.findAllByCreatorIdAndTaskCreatorTypeOrderByCreatedAtDesc(currentUserId,taskCreatorType);

        List<Task> tasks;

        if (status.equalsIgnoreCase("ALL")){
          //  tasks = taskRepository.findAllByCreatorIdAndTaskCreatorTypeAndAssignments_StatusNot(currentUserId,taskCreatorType,TaskStatus.REASSIGNED);
            tasks = taskRepository.findAllByCreatorIdAndTaskCreatorTypeOrderByCreatedAtDesc(currentUserId,taskCreatorType);
        }
        else{
            TaskStatus taskStatus;
            try{
                taskStatus = TaskStatus.valueOf(status.toUpperCase());
            }catch (IllegalArgumentException exception){
                throw  new IllegalArgumentException("Invalid task status : "+status);
            }
            tasks = taskRepository.findAllByCreatorIdAndTaskCreatorTypeAndAssignments_StatusOrderByCreatedAtDesc(
                    currentUserId,taskCreatorType,taskStatus
            );
        }

        List<TaskResponse> taskResponses = tasks.stream()
                .map(task -> {
                    TaskResponse taskResponse = new TaskResponse();
                    taskResponse.setTaskId(task.getTaskId());
                    taskResponse.setTaskDescription(task.getTaskDescription());
                    taskResponse.setTaskName(task.getTaskName());
                    taskResponse.setPriority(task.getTaskPriority());
                    taskResponse.setDueDate(task.getDueDate());
                    taskResponse.setDueTime(task.getDueTime());

                    Department taskDepartment = task.getDepartment();
                    taskResponse.setDepartment(new DepartmentResponse(taskDepartment.getDepartmentId(),taskDepartment.getDepartmentName()));

                    return taskResponse;
                }).toList();

        return taskResponses;
    }



    public List<AssigneeInfo> getAssignedInfoListByTaskId(Long taskId,String status){
        Task task = taskRepository.findById(taskId)
                .orElseThrow(()-> new ResourceNotFoundException("Task not found with id : "+taskId));

        List<AssigneeInfo> assigneeInfos;
        if (status.equalsIgnoreCase("ALL")){
            assigneeInfos = taskAssignmentRepository.findAssigneeInfoByTaskId(taskId);
        }
        else{
            TaskStatus taskStatus;
            try {
                taskStatus = TaskStatus.valueOf(status.toUpperCase());
            }catch (IllegalArgumentException exception){
                throw new IllegalArgumentException("Invalid task status : "+status);
            }

            assigneeInfos = taskAssignmentRepository.findAssigneeInfoByTaskIdAndTaskStatus(taskId,taskStatus);
        }

        // List<AssigneeInfo> assigneeInfos = taskAssignmentRepository.findAssigneeInfoByTaskId(taskId);

        return assigneeInfos;
    }


    public TaskResponse getTaskByTaskId(Long taskId){
        Task task = taskRepository.findById(taskId)
                .orElseThrow(()-> new ResourceNotFoundException("Task not found with id : "+taskId));

        TaskResponse taskResponse = new TaskResponse();
        taskResponse.setTaskId(task.getTaskId());
        taskResponse.setTaskName(task.getTaskName());
        taskResponse.setTaskDescription(task.getTaskDescription());
        taskResponse.setPriority(task.getTaskPriority());
        taskResponse.setDueTime(task.getDueTime());

        Department taskDepartment = task.getDepartment();
        taskResponse.setDepartment(new DepartmentResponse(taskDepartment.getDepartmentId(),taskDepartment.getDepartmentName()));
        taskResponse.setDueDate(task.getDueDate());

        return taskResponse;
    }


    public String deleteTaskById(Long taskId){
        Task task = taskRepository.findById(taskId)
                .orElseThrow(()-> new ResourceNotFoundException("Task not found with id : "+taskId));


        List<TaskAssignment> taskAssignments = taskAssignmentRepository.findAllEmployeesWhoTaskStatusNotCompleted(taskId);

        for (TaskAssignment taskAssignment : taskAssignments){
            try {
                taskQuartzSchedulerService.deleteTaskDeadlineOfEmployee(
                        task.getTaskId(),
                        taskAssignment.getAssignedId(),
                        taskAssignment.getAssigneeType().toString()
                );
            } catch (SchedulerException e) {
                logger.error("Failed to delete task deadline for Task ID {} to Assignee ID {}",
                        task.getTaskId(), taskAssignment.getAssignedId(), e);
            }
        }

        taskRepository.delete(task);

        return "Task delete succefully";
    }


    @Transactional
    public TaskResponse updateTaskById(UpdateTaskRequest updateTaskRequest,Long taskId){
        Task task = taskRepository.findById(taskId)
                .orElseThrow(()-> new ResourceNotFoundException("Task not found with id : "+taskId));

        task.setTaskName(updateTaskRequest.getTaskName());
        task.setTaskDescription(updateTaskRequest.getTaskDescription());
        task.setTaskPriority(updateTaskRequest.getPriority());
        task.setDueDate(updateTaskRequest.getDueDate());
        task.setDueTime(updateTaskRequest.getDueTime());

        Task saveTask =  taskRepository.save(task);



            List<TaskAssignment> taskAssignments = taskAssignmentRepository
                    .findAllEmployeesWhoTaskStatusNotCompleted(saveTask.getTaskId());

            for (TaskAssignment taskAssignment : taskAssignments){
                try
                {
                   String assignedName = "";

                    if (taskAssignment.getAssigneeType().equals(AssigneeType.EMPLOYEE)){
                      EmployeeRegister employeeRegister =  employeeRegisterRepository.findById(taskAssignment.getAssignedId())
                                .orElseThrow(()-> new ResourceNotFoundException("Employee not found : "+taskAssignment.getTaskAssignmentId()));

                      assignedName = employeeRegister.getEmployeeName();
                    }

                    if (taskAssignment.getAssigneeType().equals(AssigneeType.HEAD)){

                        Head head = headRepository.findById(taskAssignment.getAssignedId())
                                .orElseThrow(()-> new ResourceNotFoundException("Head not found with id : "+taskAssignment.getTaskAssignmentId()));

                        assignedName = head.getName();
                    }


                    taskQuartzSchedulerService.
                            updateTaskDeadline(
                                    saveTask.getTaskId(),
                                    saveTask.getTaskName(),
                                    assignedName,
                                    updateTaskRequest.getDueDate(),
                                    updateTaskRequest.getDueTime(),
                                    saveTask.getCreatorId(),
                                    saveTask.getTaskCreatorType().toString(),
                                    taskAssignment.getAssignedId(),
                                    taskAssignment.getAssigneeType().toString()
                            );
                }catch (SchedulerException e) {
                    //  throw new RuntimeException(e);
                    logger.error("Failed to update task scheduled : ",
                            taskId, e);
                }
            }


        Department taskDepartment = saveTask.getDepartment();

        TaskResponse taskResponse = new TaskResponse(
                saveTask.getTaskId(),
                saveTask.getTaskName(),
                saveTask.getTaskDescription(),
                saveTask.getTaskPriority(),
                saveTask.getDueDate(),
                saveTask.getDueTime(),
                new DepartmentResponse(taskDepartment.getDepartmentId(),taskDepartment.getDepartmentName())
        );

        return taskResponse;
    }


    public List<TaskAssignInfoResponse> getAllAssignTask(Long currentUserId,String currentUserRole,String status){

        AssigneeType currentUserAssignType = AssigneeType.valueOf(currentUserRole.toUpperCase());

        List<TaskAssignInfoResponse> tasks;

        if (status.equalsIgnoreCase("ALL")){
            tasks = taskRepository.findAllByAssignedId(currentUserId,currentUserAssignType);
        }
        else{
            TaskStatus taskStatus;
            try {
                taskStatus = TaskStatus.valueOf(status.toUpperCase());
            }catch (IllegalArgumentException exception){
                throw new IllegalArgumentException("Invalid task status : "+status);
            }
            tasks = taskRepository.findAllByAssinedIdAndStatus(currentUserId,currentUserAssignType,taskStatus);
        }

        return tasks;
    }


    public List<HeadCreatedTaskWithHeadNameResponse> getAllHeadCreatedTasksWithHeadName(String status){
        // List<HeadCreatedTaskWithHeadNameResponse> tasks = taskRepository.findAllHeadCreatedTaskWithHeadNameInResponse();
        List<HeadCreatedTaskWithHeadNameResponse> tasks;

        if (status.equalsIgnoreCase("ALL")){
            tasks = taskRepository.findAllHeadCreatedTaskWithHeadNameInResponse();
        }
        else{
            TaskStatus taskStatus;
            try {
                taskStatus = TaskStatus.valueOf(status.toUpperCase());
            }catch (IllegalArgumentException exception){
                throw new IllegalArgumentException("Invalid task status : "+status);
            }
            tasks = taskRepository.findAllHeadCreatedTaskWithTaskStatus(taskStatus);
        }

        return tasks;
    }

    public List<HeadCreatedTaskWithHeadNameResponse> getAdminCreatedTasksList(String status){
        // List<HeadCreatedTaskWithHeadNameResponse> tasks = taskRepository.findAllHeadCreatedTaskWithHeadNameInResponse();
        List<HeadCreatedTaskWithHeadNameResponse> tasks;

        if (status.equalsIgnoreCase("ALL")){
            tasks = taskRepository.findAllAdminCreatedTaskWithHeadNameInResponse();
        }
        else{
            TaskStatus taskStatus;
            try {
                taskStatus = TaskStatus.valueOf(status.toUpperCase());
            }catch (IllegalArgumentException exception){
                throw new IllegalArgumentException("Invalid task status : "+status);
            }
            tasks = taskRepository.findAllAdminCreatedTaskWithHeadNameInResponse();
        }

        return tasks;
    }


    @Transactional
    public TaskAssignInfoResponse updateAssignTask(Long taskAssignmentId,UpdateTaskAssign updateTaskAssign){

        TaskAssignment taskAssignment = taskAssignmentRepository.findById(taskAssignmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Task assignment is not found with id : "+taskAssignmentId));

        Task task = taskAssignment.getTask();

        String taskAssignedEmplName = "";

        if (taskAssignment.getAssigneeType().equals(AssigneeType.EMPLOYEE)){
         EmployeeRegister employeeRegister = employeeRegisterRepository.findById(taskAssignment.getAssignedId())
                 .orElseThrow(()-> new ResourceNotFoundException("Employee not found with id : "+taskAssignment.getAssignedId()));

         taskAssignedEmplName = employeeRegister.getEmployeeName();
        }
        else if (taskAssignment.getAssigneeType().equals(AssigneeType.HEAD)){
            Head head = headRepository.findById(taskAssignment.getAssignedId())
                    .orElseThrow(()-> new ResourceNotFoundException("Head not found with id : "+taskAssignment.getAssignedId()));
            taskAssignedEmplName = head.getName();
        }
        taskAssignment.setStatus(updateTaskAssign.getTaskStatus());
       // taskAssignment.setDelayReason(updateTaskAssign.getDelayReason());
        if (updateTaskAssign.getCompletedDate() !=null && !updateTaskAssign.getCompletedDate().isEmpty()){
            taskAssignment.setStatus(TaskStatus.COMPLETED);
            taskAssignment.setCompletedDate(LocalDate.parse(updateTaskAssign.getCompletedDate()));

                // IST timezone
                ZoneId istZone = ZoneId.of("Asia/Kolkata");

               // Current date & time in IST
                ZonedDateTime nowIST = ZonedDateTime.now(istZone);

                taskNotificationService.sendNotificationToUser(
                        task.getCreatorId(),
                        String.valueOf(task.getTaskCreatorType()),
                        "Task Successfully Completed",
                        "The task "+task.getTaskName()+" has been completed by "+taskAssignedEmplName+" on "+updateTaskAssign.getCompletedDate()+" "+
                                nowIST.format(DateTimeFormatter.ofPattern("HH:mm")),
                        nowIST.toLocalDateTime(),
                        task.getTaskId());



            try {
                taskQuartzSchedulerService.deleteTaskDeadlineOfEmployee(
                        task.getTaskId(),
                        taskAssignment.getAssignedId(),
                        taskAssignment.getAssigneeType().toString()
                        );
            } catch (SchedulerException e) {
                logger.error("Failed to delete task deadline for Task ID {} to Assignee ID {}",
                        task.getTaskId(), taskAssignment.getAssignedId(), e);
            }

        }

        if (!updateTaskAssign.getDelayReason().isEmpty() && updateTaskAssign.getDelayReason() !=null){
         TaskAssignmentDelayHistory taskAssignmentDelayHistory = new TaskAssignmentDelayHistory();
         taskAssignmentDelayHistory.setTaskAssignment(taskAssignment);
         taskAssignmentDelayHistory.setTaskStatus(updateTaskAssign.getTaskStatus());
         taskAssignmentDelayHistory.setDelayReason(updateTaskAssign.getDelayReason());
         taskAssignmentDelayHistory.setCreatedAt(ZonedDateTime.now(ZoneId.of("Asia/Kolkata")));

          taskAssignmentDelayHistoryRepository.save(taskAssignmentDelayHistory);
        }


        TaskAssignment saveTaskAssignment =  taskAssignmentRepository.save(taskAssignment);

        Task getTask = saveTaskAssignment.getTask();

        TaskAssignInfoResponse taskAssignInfoResponse = new TaskAssignInfoResponse();
        taskAssignInfoResponse.setTaskId(getTask.getTaskId());
        taskAssignInfoResponse.setTaskName(getTask.getTaskName());
        taskAssignInfoResponse.setTaskDescription(getTask.getTaskDescription());
        taskAssignInfoResponse.setPriority(getTask.getTaskPriority());
        taskAssignInfoResponse.setDueDate(getTask.getDueDate());
        taskAssignInfoResponse.setTaskAssignmentId(saveTaskAssignment.getTaskAssignmentId());
        taskAssignInfoResponse.setTaskStatus(saveTaskAssignment.getStatus());
       // taskAssignInfoResponse.setDelayReason(saveTaskAssignment.getDelayReason());
        taskAssignInfoResponse.setAssignedDate(saveTaskAssignment.getAssignedDate());
        taskAssignInfoResponse.setCompletedDate(saveTaskAssignment.getCompletedDate());

        return taskAssignInfoResponse;
    }


    public String deleteAssignerFromTheTask(Long taskAssignId){
        TaskAssignment taskAssignment = taskAssignmentRepository.findById(taskAssignId)
                .orElseThrow(()-> new ResourceNotFoundException("Task assignment id is not found with id : "+taskAssignId));


        if (taskAssignment.getStatus() == TaskStatus.COMPLETED){
            throw new IllegalStateException("You can not deleted the assigner which status is completed");
        }

        try{
            taskQuartzSchedulerService.deleteTaskDeadlineOfEmployee(
                    taskAssignment.getTask().getTaskId(),
                    taskAssignment.getAssignedId(),
                    taskAssignment.getAssigneeType().toString()
            );
        } catch (SchedulerException e) {
            logger.error("Failed to delete task deadline for Task ID {} to Assignee ID {}",
                    taskAssignment.getTask().getTaskId(), taskAssignment.getAssignedId(), e);
        }

        taskAssignmentRepository.delete(taskAssignment);

        return "Task assigner delete succefully";
    }


    public AssigneeInfo reassignTask(Long taskId,Long newAssignedId,AssigneeType assigneeType,Long replaceTaskAssignmentId){

        Task task = taskRepository.findById(taskId)
                .orElseThrow(()-> new ResourceNotFoundException("task is not found with id : "+taskId));

        // get previous taskAssignment
        TaskAssignment taskAssignment = taskAssignmentRepository.findById(replaceTaskAssignmentId)
                .orElseThrow(()-> new ResourceNotFoundException("task assignment is not found with id : "+replaceTaskAssignmentId));

        if (taskAssignment.getStatus().equals(TaskStatus.PENDING) || taskAssignment.getStatus().equals(TaskStatus.IN_PROGRESS)) {

            //update status of previous task assignment
            taskAssignment.setStatus(TaskStatus.REASSIGNED);

            taskAssignmentRepository.save(taskAssignment);

            // reassign task to new employee
            TaskAssignment newTaskAssignment = new TaskAssignment();
            newTaskAssignment.setTask(task);
            newTaskAssignment.setStatus(TaskStatus.PENDING);
            newTaskAssignment.setAssignedId(newAssignedId);
            newTaskAssignment.setAssigneeType(assigneeType);
            newTaskAssignment.setAssignedDate(LocalDate.now());
            newTaskAssignment.setReplacedTaskAssignmentId(taskAssignment.getTaskAssignmentId());


            TaskAssignment saveTaskAssignment = taskAssignmentRepository.save(newTaskAssignment);

            AssigneeInfo assigneeInfo = taskAssignmentRepository.findAssigneeInfoByTaskAssignmentId(saveTaskAssignment.getTaskAssignmentId());

            return assigneeInfo;

        }

        throw new IllegalStateException("Task cannot be reassigned because its current status is: " + taskAssignment.getStatus());

    }


    public List<TaskAssignmentHistory> getTaskAssignmentHistory(Long currentTaskAssignmentId){

        List<TaskAssignmentHistory> assigneeInfosHistory = new ArrayList<>();

        TaskAssignment currentTaskAssignment = taskAssignmentRepository.findById(currentTaskAssignmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Task assignemnt is not found with id : "+currentTaskAssignmentId));

        Long replaceTaskAssignmentId = currentTaskAssignment.getReplacedTaskAssignmentId();

        while (replaceTaskAssignmentId !=null){

            AssigneeInfo assigneeInfo = taskAssignmentRepository.findAssigneeInfoByTaskAssignmentId(replaceTaskAssignmentId);

            TaskAssignmentHistory taskAssignmentHistory = new TaskAssignmentHistory();
            taskAssignmentHistory.setUserName(assigneeInfo.getUserName());
            taskAssignmentHistory.setEmailId(assigneeInfo.getEmailId());
            taskAssignmentHistory.setAssigneeDate(assigneeInfo.getAssignedDate());

            assigneeInfosHistory.add(taskAssignmentHistory);

            replaceTaskAssignmentId = assigneeInfo.getReplacedTaskAssignmentId();
        }

        return assigneeInfosHistory;
    }


     public List<EmployeeTaskSummary> getEmployeeTaskSummaries(Long currentUserId,String currentUserRole){

        if (currentUserRole.equals("ADMIN")) {
            List<EmployeeTaskSummaryInterface> employeeTaskSummaryInterfaces = taskAssignmentRepository.getEmployeeTaskSummary();

            List<EmployeeTaskSummary> employeeTaskSummaries = employeeTaskSummaryInterfaces
                    .stream().map(
                            summary -> new EmployeeTaskSummary(
                                    summary.getEmployeeId(),
                                    summary.getEmailId(),
                                    summary.getEmployeeName(),
                                    summary.getEmployeeZone(),
                                    summary.getEmployeeStatus(),
                                    summary.getAssignedTaskCount(),
                                    summary.getCompletedTaskCount(),
                                    summary.getPendingTaskCount(),
                                    summary.getProgressTaskCount(),
                                    summary.getReassignedTaskCount()
                            )
                    ).toList();

            return employeeTaskSummaries;
        } else if (currentUserRole.equals("HEAD")) {
            Head head = headRepository.findById(currentUserId)
                    .orElseThrow(()-> new ResourceNotFoundException("Head not found with id : "+currentUserId));

            List<EmployeeTaskSummaryInterface> employeeTaskSummaryInterfaces = taskAssignmentRepository
                    .getEmployeeTaskSummaryByDepartmentId(head.getDepartment().getDepartmentId());

            List<EmployeeTaskSummary> employeeTaskSummaries = employeeTaskSummaryInterfaces
                    .stream().map(
                            summary -> new EmployeeTaskSummary(
                                    summary.getEmployeeId(),
                                    summary.getEmailId(),
                                    summary.getEmployeeName(),
                                    summary.getEmployeeZone(),
                                    summary.getEmployeeStatus(),
                                    summary.getAssignedTaskCount(),
                                    summary.getCompletedTaskCount(),
                                    summary.getPendingTaskCount(),
                                    summary.getProgressTaskCount(),
                                    summary.getReassignedTaskCount()
                            )
                    ).toList();

            return employeeTaskSummaries;

        }
        throw new UnauthorizedException("You doesnt have permission to used this api");
     }


     public List<HeadTaskSummary> getHeadTaskSummaries(){

        List<HeadTaskSummaryInterface> headTaskSummaryInterfaces = taskAssignmentRepository.getHeadTaskSummary();

        List<HeadTaskSummary> headTaskSummaries = headTaskSummaryInterfaces
                .stream().map(
                        summary -> new HeadTaskSummary(
                             summary.getHeadId(),
                             summary.getName(),
                             summary.getEmailId(),
                             summary.getGender(),
                             summary.getPhoneNumber(),
                             summary.getEmployeeStatus(),
                             summary.getEmployeeZone(),
                             summary.getAssignedTaskCount(),
                             summary.getCompletedTaskCount(),
                             summary.getPendingTaskCount(),
                             summary.getProgressTaskCount(),
                             summary.getReassignedTaskCount()
                        )
                ).toList();

        return headTaskSummaries;
     }


     public List<TaskAssignmentDelayHistoryResponse> getTaskAssignmentDelayHistoryByTaskAssignmentId(Long taskAssignmentId){

        TaskAssignment taskAssignment = taskAssignmentRepository.findById(taskAssignmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Task Assignmnet not found with id : "+taskAssignmentId));

        List<TaskAssignmentDelayHistory> taskAssignmentDelayHistories = taskAssignmentDelayHistoryRepository
                .findAllByTaskAssignment(taskAssignment);

        List<TaskAssignmentDelayHistoryResponse> responses = taskAssignmentDelayHistories.stream()
                .map(history -> {
                    TaskAssignmentDelayHistoryResponse taskAssignmentDelayHistoryResponse = new TaskAssignmentDelayHistoryResponse();
                    taskAssignmentDelayHistoryResponse.setDate(history.getCreatedAt().toLocalDate());
                    taskAssignmentDelayHistoryResponse.setTime(history.getCreatedAt().toLocalTime());
                    taskAssignmentDelayHistoryResponse.setDelayReason(history.getDelayReason());
                    taskAssignmentDelayHistoryResponse.setTaskStatus(history.getTaskStatus());

                    return taskAssignmentDelayHistoryResponse;
                }).toList();

        return responses;
     }

}