//package com.nagpurproperty.NagpurProperty.DTO.TaskDto;
//
//import com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType;
//import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;
//
//import java.time.LocalDate;
//
//public class AssigneeInfo {
//    private Long assigneeId;
//    private AssigneeType assigneeType;
//    private String userName;
//    private String emailId;
//    private TaskStatus taskStatus;
//    private String delayReason;
//    private LocalDate assignedDate;
//    private LocalDate completedDate;
//
//    public AssigneeInfo() {
//    }
//
//
//
//    public AssigneeInfo(Long assigneeId, AssigneeType assigneeType, String userName, String emailId, TaskStatus taskStatus, String delayReason, LocalDate assignedDate, LocalDate completedDate) {
//        this.assigneeId = assigneeId;
//        this.assigneeType = assigneeType;
//        this.userName = userName;
//        this.emailId = emailId;
//        this.taskStatus = taskStatus;
//        this.delayReason = delayReason;
//        this.assignedDate = assignedDate;
//        this.completedDate = completedDate;
//    }
//
//    public Long getAssigneeId() {
//        return assigneeId;
//    }
//
//    public void setAssigneeId(Long assigneeId) {
//        this.assigneeId = assigneeId;
//    }
//
//    public AssigneeType getAssigneeType() {
//        return assigneeType;
//    }
//
//    public void setAssigneeType(AssigneeType assigneeType) {
//        this.assigneeType = assigneeType;
//    }
//
//    public String getUserName() {
//        return userName;
//    }
//
//    public void setUserName(String userName) {
//        this.userName = userName;
//    }
//
//    public String getEmailId() {
//        return emailId;
//    }
//
//    public void setEmailId(String emailId) {
//        this.emailId = emailId;
//    }
//
//    public TaskStatus getTaskStatus() {
//        return taskStatus;
//    }
//
//    public void setTaskStatus(TaskStatus taskStatus) {
//        this.taskStatus = taskStatus;
//    }
//
//    public String getDelayReason() {
//        return delayReason;
//    }
//
//    public void setDelayReason(String delayReason) {
//        this.delayReason = delayReason;
//    }
//
//    public LocalDate getAssignedDate() {
//        return assignedDate;
//    }
//
//    public void setAssignedDate(LocalDate assignedDate) {
//        this.assignedDate = assignedDate;
//    }
//
//    public LocalDate getCompletedDate() {
//        return completedDate;
//    }
//
//    public void setCompletedDate(LocalDate completedDate) {
//        this.completedDate = completedDate;
//    }
//}

package com.nagpurproperty.NagpurProperty.DTO.TaskDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;

import java.time.LocalDate;

public class AssigneeInfo {
    private Long taskAssignedId;
    private Long assigneeId;
    private AssigneeType assigneeType;
    private String userName;
    private String emailId;
    private TaskStatus taskStatus;
   // private String delayReason;
    private LocalDate assignedDate;
    private LocalDate completedDate;
    private Long replacedTaskAssignmentId;

    public AssigneeInfo() {
    }

//    public AssigneeInfo(Long assigneeId, AssigneeType assigneeType, String userName, String emailId) {
//        this.assigneeId = assigneeId;
//        this.assigneeType = assigneeType;
//        this.userName = userName;
//        this.emailId = emailId;
//    }

//    public AssigneeInfo(Long assigneeId, AssigneeType assigneeType, String userName, String emailId, TaskStatus taskStatus, String delayReason, LocalDate assignedDate, LocalDate completedDate) {
//        this.assigneeId = assigneeId;
//        this.assigneeType = assigneeType;
//        this.userName = userName;
//        this.emailId = emailId;
//        this.taskStatus = taskStatus;
//        this.delayReason = delayReason;
//        this.assignedDate = assignedDate;
//        this.completedDate = completedDate;
//    }


//    public AssigneeInfo(Long taskAssignedId, Long assigneeId, AssigneeType assigneeType, String userName, String emailId, TaskStatus taskStatus, String delayReason, LocalDate assignedDate, LocalDate completedDate, Long replacedTaskAssignmentId) {
//        this.taskAssignedId = taskAssignedId;
//        this.assigneeId = assigneeId;
//        this.assigneeType = assigneeType;
//        this.userName = userName;
//        this.emailId = emailId;
//        this.taskStatus = taskStatus;
//        this.delayReason = delayReason;
//        this.assignedDate = assignedDate;
//        this.completedDate = completedDate;
//        this.replacedTaskAssignmentId = replacedTaskAssignmentId;
//    }


    public AssigneeInfo(Long taskAssignedId, Long assigneeId, AssigneeType assigneeType, String userName, String emailId, TaskStatus taskStatus, LocalDate assignedDate, LocalDate completedDate, Long replacedTaskAssignmentId) {
        this.taskAssignedId = taskAssignedId;
        this.assigneeId = assigneeId;
        this.assigneeType = assigneeType;
        this.userName = userName;
        this.emailId = emailId;
        this.taskStatus = taskStatus;
        this.assignedDate = assignedDate;
        this.completedDate = completedDate;
        this.replacedTaskAssignmentId = replacedTaskAssignmentId;
    }

    public Long getAssigneeId() {
        return assigneeId;
    }

    public void setAssigneeId(Long assigneeId) {
        this.assigneeId = assigneeId;
    }

    public AssigneeType getAssigneeType() {
        return assigneeType;
    }

    public void setAssigneeType(AssigneeType assigneeType) {
        this.assigneeType = assigneeType;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public TaskStatus getTaskStatus() {
        return taskStatus;
    }

    public void setTaskStatus(TaskStatus taskStatus) {
        this.taskStatus = taskStatus;
    }

//    public String getDelayReason() {
//        return delayReason;
//    }
//
//    public void setDelayReason(String delayReason) {
//        this.delayReason = delayReason;
//    }

    public LocalDate getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(LocalDate assignedDate) {
        this.assignedDate = assignedDate;
    }

    public LocalDate getCompletedDate() {
        return completedDate;
    }

    public void setCompletedDate(LocalDate completedDate) {
        this.completedDate = completedDate;
    }

    public Long getTaskAssignedId() {
        return taskAssignedId;
    }

    public void setTaskAssignedId(Long taskAssignedId) {
        this.taskAssignedId = taskAssignedId;
    }

    public Long getReplacedTaskAssignmentId() {
        return replacedTaskAssignmentId;
    }

    public void setReplacedTaskAssignmentId(Long replacedTaskAssignmentId) {
        this.replacedTaskAssignmentId = replacedTaskAssignmentId;
    }
}