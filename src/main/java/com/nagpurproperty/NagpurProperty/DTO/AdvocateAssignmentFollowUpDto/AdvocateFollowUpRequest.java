package com.nagpurproperty.NagpurProperty.DTO.AdvocateAssignmentFollowUpDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.WorkStatus;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import org.springframework.beans.factory.InitializingBean;

import java.time.LocalDate;

public class AdvocateFollowUpRequest {

    @NotNull(message = "Follow-up date is required.")
    private LocalDate followUpDate;

    private String remark;

    @NotNull(message = "Status is required.")
    private WorkStatus status;

   // @Null(message = "Next follow-up date must be null when status is COMPLETED")
    private LocalDate nextFollowUpDate;

    private String outCome;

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



//    @AssertTrue(message = "Next follow-up date must be null when status is COMPLETED")
//    public boolean isNextFollowUpValid() {
//        if (status == WorkStatus.COMPLETED) {
//            return nextFollowUpDate == null;
//        }
//        return true; // valid for all other statuses
//    }

}
