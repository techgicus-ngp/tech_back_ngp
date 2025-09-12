package com.nagpurproperty.NagpurProperty.Service;


import com.google.firebase.messaging.FirebaseMessagingException;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.DepartmentResponse;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.EmployeeRegisterResponse;
import com.nagpurproperty.NagpurProperty.DTO.TaskDto.*;
import com.nagpurproperty.NagpurProperty.Entity.*;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.EmployeeZone;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskCreatorType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;
import com.nagpurproperty.NagpurProperty.Exception.ResourceNotFoundException;
import com.nagpurproperty.NagpurProperty.Exception.UnauthorizedException;
import com.nagpurproperty.NagpurProperty.Mapper.EmployeeRegisterMapper;
import com.nagpurproperty.NagpurProperty.Repository.*;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.s3.endpoints.internal.Value;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private TaskRepository taskRepository;
    private TaskAssignmentRepository taskAssignmentRepository;
    private DepartmentRepository departmentRepository;
    private EmployeeRegisterRepository employeeRegisterRepository;
    private HeadRepository headRepository;
   private TaskNotificationService taskNotificationService;
   private EmployeeRegisterMapper employeeRegisterMapper;


    private static final Logger logger = LoggerFactory.getLogger(TaskService.class);

    @Autowired
    public TaskService(TaskRepository taskRepository, TaskAssignmentRepository taskAssignmentRepository, DepartmentRepository departmentRepository, EmployeeRegisterRepository employeeRegisterRepository, HeadRepository headRepository, TaskNotificationService taskNotificationService, EmployeeRegisterMapper employeeRegisterMapper) {
        this.taskRepository = taskRepository;
        this.taskAssignmentRepository = taskAssignmentRepository;
        this.departmentRepository = departmentRepository;
        this.employeeRegisterRepository = employeeRegisterRepository;
        this.headRepository = headRepository;
        this.taskNotificationService = taskNotificationService;
        this.employeeRegisterMapper = employeeRegisterMapper;
    }

    //   @Transactional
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
        task.setCreatedAt(LocalDateTime.now());

        List<TaskAssignment> assignments = new ArrayList<>();

        for (AssigneeInfo assigneeInfo : taskRequest.getAssignees()) {
            // Validate allowed assignee types based on role
            if (currentUserRole.equals("ROLE_Admin")) {
                task.setTaskCreatorType(TaskCreatorType.ADMIN);
                if (assigneeInfo.getAssigneeType() == AssigneeType.EMPLOYEE) {
                    employeeRegisterRepository.findById(assigneeInfo.getAssigneeId())
                            .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + assigneeInfo.getAssigneeId()));
                } else if (assigneeInfo.getAssigneeType() == AssigneeType.HEAD) {
                    headRepository.findById(assigneeInfo.getAssigneeId())
                            .orElseThrow(() -> new RuntimeException("Head not found with ID: " + assigneeInfo.getAssigneeId()));
                } else {
                    throw new RuntimeException("Invalid assignee type for admin");
                }

            } else if (currentUserRole.equals("ROLE_Head")) {
                task.setTaskCreatorType(TaskCreatorType.HEAD);
                if (assigneeInfo.getAssigneeType() != AssigneeType.EMPLOYEE) {
                    throw new UnauthorizedException("Heads can only assign tasks to employees");
                }

                employeeRegisterRepository.findById(assigneeInfo.getAssigneeId())
                        .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + assigneeInfo.getAssigneeId()));

            } else {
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
                    ".Plaese complete it by "+taskAssignment.getTask().getDueDate();

            try {
                taskNotificationService.sendNotificationToUser(taskAssignment.getAssignedId(),
                        taskAssignment.getAssigneeType().toString(),title,body,LocalDateTime.now(),taskAssignment.getTask().getTaskId());
            } catch (FirebaseMessagingException e) {
                throw new RuntimeException(e);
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


        return taskResponse;
    }



    public List<TaskResponse> getCreatedTasks(Long currentUserId,String currentUserRole,String status){

        TaskCreatorType taskCreatorType = TaskCreatorType.valueOf(currentUserRole.toUpperCase());

        //  List<Task> tasks = taskRepository.findAllByCreatorIdAndTaskCreatorType(currentUserId,taskCreatorType);

        List<Task> tasks;

        if (status.equalsIgnoreCase("ALL")){
            tasks = taskRepository.findAllByCreatorIdAndTaskCreatorTypeAndAssignments_StatusNot(currentUserId,taskCreatorType,TaskStatus.REASSIGNED);
        }
        else{
            TaskStatus taskStatus;
            try{
                taskStatus = TaskStatus.valueOf(status.toUpperCase());
            }catch (IllegalArgumentException exception){
                throw  new IllegalArgumentException("Invalid task status : "+status);
            }
            tasks = taskRepository.findAllByCreatorIdAndTaskCreatorTypeAndAssignments_Status(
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

        Department taskDepartment = task.getDepartment();
        taskResponse.setDepartment(new DepartmentResponse(taskDepartment.getDepartmentId(),taskDepartment.getDepartmentName()));
        taskResponse.setDueDate(task.getDueDate());

        return taskResponse;
    }


    public String deleteTaskById(Long taskId){
        Task task = taskRepository.findById(taskId)
                .orElseThrow(()-> new ResourceNotFoundException("Task not found with id : "+taskId));

        taskRepository.delete(task);

        return "Task delete succefully";
    }


    public TaskResponse updateTaskById(UpdateTaskRequest updateTaskRequest,Long taskId){
        Task task = taskRepository.findById(taskId)
                .orElseThrow(()-> new ResourceNotFoundException("Task not found with id : "+taskId));

        task.setTaskName(updateTaskRequest.getTaskName());
        task.setTaskDescription(updateTaskRequest.getTaskDescription());
        task.setTaskPriority(updateTaskRequest.getPriority());
        task.setDueDate(updateTaskRequest.getDueDate());

        Task saveTask =  taskRepository.save(task);

        Department taskDepartment = saveTask.getDepartment();

        TaskResponse taskResponse = new TaskResponse(
                saveTask.getTaskId(),
                saveTask.getTaskName(),
                saveTask.getTaskDescription(),
                saveTask.getTaskPriority(),
                saveTask.getDueDate(),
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


    public TaskAssignInfoResponse updateAssignTask(Long taskAssignmentId,UpdateTaskAssign updateTaskAssign){

        TaskAssignment taskAssignment = taskAssignmentRepository.findById(taskAssignmentId)
                .orElseThrow(()-> new ResourceNotFoundException("Task assignment is not found with id : "+taskAssignmentId));



        taskAssignment.setStatus(updateTaskAssign.getTaskStatus());
        taskAssignment.setDelayReason(updateTaskAssign.getDelayReason());
        if (updateTaskAssign.getCompletedDate() !=null && !updateTaskAssign.getCompletedDate().isEmpty()){
            taskAssignment.setStatus(TaskStatus.COMPLETED);
            taskAssignment.setCompletedDate(LocalDate.parse(updateTaskAssign.getCompletedDate()));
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
        taskAssignInfoResponse.setDelayReason(saveTaskAssignment.getDelayReason());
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


     public List<EmployeeTaskSummary> getEmployeeTaskSummaries(){
        List<EmployeeTaskSummaryInterface> employeeTaskSummaryInterfaces = taskAssignmentRepository.getEmployeeTaskSummary();

        List<EmployeeTaskSummary> employeeTaskSummaries = employeeTaskSummaryInterfaces
                .stream().map(
                        summary-> new EmployeeTaskSummary(
                                summary.getEmployeeId(),
                                summary.getEmailId(),
                                summary.getEmployeeName(),
                                summary.getEmployeeZone(),
                                summary.getEmployeeStatus(),
                                summary.getAssignedTaskCount(),
                                summary.getCompletedTaskCount(),
                                summary.getPendingTaskCount()
                        )
                ).toList();

        return employeeTaskSummaries;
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
                             summary.getPendingTaskCount()
                        )
                ).toList();

        return headTaskSummaries;
     }
}