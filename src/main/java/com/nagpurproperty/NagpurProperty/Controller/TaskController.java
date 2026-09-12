package com.nagpurproperty.NagpurProperty.Controller;


import com.nagpurproperty.NagpurProperty.DTO.TaskDto.*;
import com.nagpurproperty.NagpurProperty.Entity.TaskAssignmentDelayHistory;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType;
import com.nagpurproperty.NagpurProperty.Security.MyUserDetails;
import com.nagpurproperty.NagpurProperty.Service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class TaskController {

    private TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }


    @PostMapping("/created/task")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<TaskResponse> createAndAssignTask(@RequestBody TaskRequest taskRequest, Authentication authentication){
        // String currentUserRole = authentication.getAuthorities().iterator().next().getAuthority();

        MyUserDetails userDetails = (MyUserDetails) authentication.getPrincipal();
        Long currentUserId = userDetails.getId();
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        List<String> roles = authorities.stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        String currentUserRole = roles.isEmpty() ? null : roles.get(0);

        return ResponseEntity.ok(taskService.createAndAssignTask(taskRequest,currentUserRole,currentUserId));
    }



    @GetMapping("/created/task")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public List<TaskResponse> getCreatedTasks(Authentication authentication,
                                              @RequestParam(value = "status",required = false,defaultValue = "ALL")String status){
        MyUserDetails userDetails = (MyUserDetails) authentication.getPrincipal();
        Long currentUserId = userDetails.getId();
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        List<String> roles = authorities.stream()
                .map(GrantedAuthority::getAuthority)
                .map(role-> role.replace("ROLE_",""))
                .toList();

        String currentUserRole = roles.isEmpty() ? null : roles.get(0);

        return taskService.getCreatedTasks(currentUserId,currentUserRole,status);

    }


    @GetMapping("/task/{taskId}/assign-info-list")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public List<AssigneeInfo> getAssignedInfoListByTaskId(@PathVariable Long taskId,
                                                          @RequestParam(value = "status",required = false,defaultValue = "All")String status){
        return taskService.getAssignedInfoListByTaskId(taskId,status);
    }


    @GetMapping("/task/{taskId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<TaskResponse> getTaskByTaskId(@PathVariable Long taskId){
        return ResponseEntity.ok(taskService.getTaskByTaskId(taskId));
    }


    @DeleteMapping("/task/{taskId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<String> deleteTaskById(@PathVariable Long taskId,Authentication authentication){
        return ResponseEntity.ok(taskService.deleteTaskById(taskId));
    }


    @PutMapping("/task/{taskId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<TaskResponse> updateTaskById(@RequestBody UpdateTaskRequest updateTaskRequest,@PathVariable Long taskId){
        return ResponseEntity.ok(taskService.updateTaskById(updateTaskRequest,taskId));
    }


    @GetMapping("/get/assign/tasks")
    @PreAuthorize("hasAnyRole('Head','Employee')")
    public List<TaskAssignInfoResponse> getAssignTasks(Authentication authentication,
                                                       @RequestParam(value = "status",required = false,defaultValue = "ALL")String status){

        MyUserDetails userDetails = (MyUserDetails) authentication.getPrincipal();
        Long currentUserId = userDetails.getId();
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        List<String> roles = authorities.stream()
                .map(GrantedAuthority::getAuthority)
                .map(role-> role.replace("ROLE_",""))
                .toList();

        String currentUserRole = roles.isEmpty() ? null : roles.get(0);

        return taskService.getAllAssignTask(currentUserId,currentUserRole,status);
    }


    @GetMapping("/get/head-created/tasks")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public List<HeadCreatedTaskWithHeadNameResponse> getHeadsTasksWithHeadName(
            @RequestParam(value = "status",required = false,defaultValue = "ALL")String status){
        return taskService.getAllHeadCreatedTasksWithHeadName(status);
    }

    @GetMapping("/get/admin-created/tasks")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public List<HeadCreatedTaskWithHeadNameResponse> getAdminCreatedTaskList(
            @RequestParam(value = "status",required = false,defaultValue = "ALL")String status){
        return taskService.getAdminCreatedTasksList(status);
    }


    @PutMapping("/update/assign-task/{taskAssignmentId}")
    @PreAuthorize("hasAnyRole('Head','Employee')")
    public TaskAssignInfoResponse updateAssignTask(@PathVariable Long taskAssignmentId,
                                                   @RequestBody UpdateTaskAssign updateTaskAssign){
        return taskService.updateAssignTask(taskAssignmentId,updateTaskAssign);
    }


    @DeleteMapping("/delete/taskAssignId/{taskAssignId}")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<String> deleteAssignerFromTheTask(@PathVariable Long taskAssignId){
        return ResponseEntity.ok(taskService.deleteAssignerFromTheTask(taskAssignId));
    }


    @PostMapping("/task/{taskId}/reassign")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<AssigneeInfo> reassignTask(@PathVariable Long taskId,
                                                     @RequestParam Long newAssignedId,
                                                     @RequestParam AssigneeType newAssigneeType,
                                                     @RequestParam Long replaceTaskAssignmentId){

        return ResponseEntity.ok(taskService.reassignTask(taskId,newAssignedId,newAssigneeType,replaceTaskAssignmentId));
    }



    @GetMapping("/task-assignment/{taskAssignmentId}/history")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public List<TaskAssignmentHistory> getTaskAssignmentHistory(@PathVariable Long taskAssignmentId){
        return taskService.getTaskAssignmentHistory(taskAssignmentId);
    }



    @GetMapping("/get/employee-task-summaries")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Head')")
    public ResponseEntity<List<EmployeeTaskSummary>> getEmployeeTaskSummaries(Authentication authentication){
        MyUserDetails myUserDetails = (MyUserDetails) authentication.getPrincipal();
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        List<String> roles = authorities.stream()
                .map(GrantedAuthority::getAuthority)
                .map(role-> role.replace("ROLE_",""))
                .toList();

        String currentUserRole = roles.isEmpty() ? null : roles.get(0).trim().toUpperCase();

        Long currentUserId = myUserDetails.getId();
        return ResponseEntity.ok(taskService.getEmployeeTaskSummaries(currentUserId,currentUserRole));
    }


    @GetMapping("/get/head-task-summaries")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin')")
    public ResponseEntity<List<HeadTaskSummary>> getHeadTaskSummaries(){
        return ResponseEntity.ok(taskService.getHeadTaskSummaries());
    }

    @GetMapping("/get/taskAssignment/{taskAssignmentId}/delay-history")
    @PreAuthorize("hasAnyRole('Admin','SuperAdmin','Employee','Head')")
    public List<TaskAssignmentDelayHistoryResponse> getTaskAssignmentDelayHistoryByTaskAssignmentId(@PathVariable Long taskAssignmentId){
        return taskService.getTaskAssignmentDelayHistoryByTaskAssignmentId(taskAssignmentId);
    }




}