package com.nagpurproperty.NagpurProperty.Entity;


import com.nagpurproperty.NagpurProperty.Entity.enumeration.WorkStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.List;

@Entity
public class AdvocateAssignment {


      @Id
      @GeneratedValue(strategy = GenerationType.IDENTITY)
      private Long advocateAssignmentId;


      @ManyToOne
      @JoinColumn(name = "advocate_id",nullable = false)
      private Advocate advocate;


      @ManyToOne
      @JoinColumn(name = "employee_id",nullable = false)
      private EmployeeRegister employeeRegister;

      @Column(columnDefinition = "TEXT",nullable = false)
      private String workDescription;

      @Column(nullable = false)
      private LocalDate assignedDate;

   // private LocalDate nextFollowUpDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WorkStatus status = WorkStatus.PENDING;

    @OneToMany(mappedBy = "assignment",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<AdvocateFollowUp> advocateFollowUp;

    private LocalDate completedDate;


    private String img;

    public Long getAdvocateAssignmentId() {
        return advocateAssignmentId;
    }

    public void setAdvocateAssignmentId(Long advocateAssignmentId) {
        this.advocateAssignmentId = advocateAssignmentId;
    }

    public Advocate getAdvocate() {
        return advocate;
    }

    public void setAdvocate(Advocate advocate) {
        this.advocate = advocate;
    }

    public EmployeeRegister getEmployeeRegister() {
        return employeeRegister;
    }

    public void setEmployeeRegister(EmployeeRegister employeeRegister) {
        this.employeeRegister = employeeRegister;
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

    public List<AdvocateFollowUp> getAdvocateFollowUp() {
        return advocateFollowUp;
    }

    public void setAdvocateFollowUp(List<AdvocateFollowUp> advocateFollowUp) {
        this.advocateFollowUp = advocateFollowUp;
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
