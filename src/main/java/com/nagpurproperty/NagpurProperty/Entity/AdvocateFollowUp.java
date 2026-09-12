package com.nagpurproperty.NagpurProperty.Entity;


import com.nagpurproperty.NagpurProperty.Entity.enumeration.FollowupTransferType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.WorkStatus;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class AdvocateFollowUp {

      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long advocateFollowUpId;

    @ManyToOne
    @JoinColumn(name = "assignment_id")
    private AdvocateAssignment assignment;

//    @ManyToOne
//    @JoinColumn(name = "performed_by_employee_id", nullable = false)
//    private EmployeeRegister performedBy; // WHO actually did the follow-up

//    @ManyToOne
//    @JoinColumn(name = "transferred_to_employee_id")
//    private EmployeeRegister transferredToEmployee;

    @Column(nullable = false)
    private LocalDate followUpDate;

    @Column(columnDefinition = "TEXT")
    private String remark;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WorkStatus status;

    private LocalDate nextFollowUpDate;

    private String outCome;

    @Enumerated(EnumType.STRING)
    @Column(name = "transfer_type", nullable = false)
    private FollowupTransferType transferType = FollowupTransferType.NONE;


    private String img;

    public Long getAdvocateFollowUpId() {
        return advocateFollowUpId;
    }

    public void setAdvocateFollowUpId(Long advocateFollowUpId) {
        this.advocateFollowUpId = advocateFollowUpId;
    }

    public AdvocateAssignment getAssignment() {
        return assignment;
    }

    public void setAssignment(AdvocateAssignment assignment) {
        this.assignment = assignment;
    }

    public LocalDate getFollowUpDate() {
        return followUpDate;
    }

    public void setFollowUpDate(LocalDate followUpDate) {
        this.followUpDate = followUpDate;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public WorkStatus getStatus() {
        return status;
    }

    public void setStatus(WorkStatus status) {
        this.status = status;
    }

    public LocalDate getNextFollowUpDate() {
        return nextFollowUpDate;
    }

    public void setNextFollowUpDate(LocalDate nextFollowUpDate) {
        this.nextFollowUpDate = nextFollowUpDate;
    }

    public String getOutCome() {
        return outCome;
    }

    public void setOutCome(String outCome) {
        this.outCome = outCome;
    }

//    public EmployeeRegister getPerformedBy() {
//        return performedBy;
//    }
//
//    public void setPerformedBy(EmployeeRegister performedBy) {
//        this.performedBy = performedBy;
//    }

    public FollowupTransferType getTransferType() {
        return transferType;
    }

    public void setTransferType(FollowupTransferType transferType) {
        this.transferType = transferType;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    //    public EmployeeRegister getTransferredToEmployee() {
//        return transferredToEmployee;
//    }
//
//    public void setTransferredToEmployee(EmployeeRegister transferredToEmployee) {
//        this.transferredToEmployee = transferredToEmployee;
//    }
}
