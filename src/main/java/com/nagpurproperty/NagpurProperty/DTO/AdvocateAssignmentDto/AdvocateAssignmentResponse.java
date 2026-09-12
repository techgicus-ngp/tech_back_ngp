package com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.WorkStatus;

import java.time.LocalDate;

public class AdvocateAssignmentResponse {
    private Long advocateAssignmentId;
    private Long employeeId;
    private String employeeName;
    private Long advocateId;
    private String advocateName;
    private String workDescription;
    private LocalDate assignedDate;
  //  private LocalDate nextFollowUpDate;
    private WorkStatus status;
    private LocalDate completedDate;
    private String img;

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public Long getAdvocateId() {
        return advocateId;
    }

    public void setAdvocateId(Long advocateId) {
        this.advocateId = advocateId;
    }

    public String getAdvocateName() {
        return advocateName;
    }

    public void setAdvocateName(String advocateName) {
        this.advocateName = advocateName;
    }

    public String getWorkDescription() {
        return workDescription;
    }

    public void setWorkDescription(String workDescription) {
        this.workDescription = workDescription;
    }

    public LocalDate getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(LocalDate assignedDate) {
        this.assignedDate = assignedDate;
    }

//    public LocalDate getNextFollowUpDate() {
//        return nextFollowUpDate;
//    }
//
//    public void setNextFollowUpDate(LocalDate nextFollowUpDate) {
//        this.nextFollowUpDate = nextFollowUpDate;
//    }

    public WorkStatus getStatus() {
        return status;
    }

    public void setStatus(WorkStatus status) {
        this.status = status;
    }

    public Long getAdvocateAssignmentId() {
        return advocateAssignmentId;
    }

    public void setAdvocateAssignmentId(Long advocateAssignmentId) {
        this.advocateAssignmentId = advocateAssignmentId;
    }

    public LocalDate getCompletedDate() {
        return completedDate;
    }

    public void setCompletedDate(LocalDate completedDate) {
        this.completedDate = completedDate;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }
}
