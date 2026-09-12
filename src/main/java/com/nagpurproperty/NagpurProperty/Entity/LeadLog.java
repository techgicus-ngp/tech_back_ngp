package com.nagpurproperty.NagpurProperty.Entity;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.FollowUpType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZonedDateTime;
import java.util.Date;

@Entity
public class LeadLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "log_date")
    private LocalDate logDate;
    private LeadStatus status;
    private String remark;

    @ManyToOne
    private Lead lead;


  //  private ZonedDateTime nextFollowUpDateTime;

    private LocalDateTime nextFollowUpDateTime;

    @Enumerated(EnumType.STRING)
    private FollowUpType nextFollowUpType;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public LeadStatus getStatus() {
        return status;
    }

    public void setStatus(LeadStatus status) {
        this.status = status;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public Lead getLead() {
        return lead;
    }

    public void setLead(Lead lead) {
        this.lead = lead;
    }

    public LocalDate getLogDate() {
        return logDate;
    }

    public void setLogDate(LocalDate logDate) {
        this.logDate = logDate;
    }

//    public ZonedDateTime getNextFollowUpDateTime() {
//        return nextFollowUpDateTime;
//    }
//
//    public void setNextFollowUpDateTime(ZonedDateTime nextFollowUpDateTime) {
//        this.nextFollowUpDateTime = nextFollowUpDateTime;
//    }


    public LocalDateTime getNextFollowUpDateTime() {
        return nextFollowUpDateTime;
    }

    public void setNextFollowUpDateTime(LocalDateTime nextFollowUpDateTime) {
        this.nextFollowUpDateTime = nextFollowUpDateTime;
    }

    public FollowUpType getNextFollowUpType() {
        return nextFollowUpType;
    }

    public void setNextFollowUpType(FollowUpType nextFollowUpType) {
        this.nextFollowUpType = nextFollowUpType;
    }
}