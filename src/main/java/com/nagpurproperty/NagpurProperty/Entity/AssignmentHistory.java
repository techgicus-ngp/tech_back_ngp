package com.nagpurproperty.NagpurProperty.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
public class AssignmentHistory {

     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long historyId;


     @ManyToOne
     @JoinColumn(name = "assignment_id",nullable = false)
     private AdvocateAssignment assignment;

     @ManyToOne
     @JoinColumn(name = "old_advocate_id")
     private Advocate oldAdvocate;


     @ManyToOne
     @JoinColumn(name = "new_advocate_id")
     private Advocate newAdvocate;


     @ManyToOne
     @JoinColumn(name = "old_employee_id")
     private EmployeeRegister oldEmployee;


     @ManyToOne
     @JoinColumn(name = "new_employee_id")
     private EmployeeRegister newEmployee;

     private String reason;
     private LocalDate changedOn;

    public Long getHistoryId() {
        return historyId;
    }

    public void setHistoryId(Long historyId) {
        this.historyId = historyId;
    }

    public AdvocateAssignment getAssignment() {
        return assignment;
    }

    public void setAssignment(AdvocateAssignment assignment) {
        this.assignment = assignment;
    }

    public Advocate getOldAdvocate() {
        return oldAdvocate;
    }

    public void setOldAdvocate(Advocate oldAdvocate) {
        this.oldAdvocate = oldAdvocate;
    }

    public Advocate getNewAdvocate() {
        return newAdvocate;
    }

    public void setNewAdvocate(Advocate newAdvocate) {
        this.newAdvocate = newAdvocate;
    }

    public EmployeeRegister getOldEmployee() {
        return oldEmployee;
    }

    public void setOldEmployee(EmployeeRegister oldEmployee) {
        this.oldEmployee = oldEmployee;
    }

    public EmployeeRegister getNewEmployee() {
        return newEmployee;
    }

    public void setNewEmployee(EmployeeRegister newEmployee) {
        this.newEmployee = newEmployee;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public LocalDate getChangedOn() {
        return changedOn;
    }

    public void setChangedOn(LocalDate changedOn) {
        this.changedOn = changedOn;
    }
}
