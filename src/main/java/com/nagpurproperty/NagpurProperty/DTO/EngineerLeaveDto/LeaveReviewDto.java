package com.nagpurproperty.NagpurProperty.DTO.EngineerLeaveDto;

import com.nagpurproperty.NagpurProperty.Entity.LeaveRequest;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LeaveReviewDto {

    @NotNull(message = "Leave status is required")
    private LeaveRequest.LeaveStatus leaveStatus; // APPROVED or REJECTED

    @Size(max = 500, message = "Remark cannot exceed 500 characters")
    private String reviewRemark;
}
