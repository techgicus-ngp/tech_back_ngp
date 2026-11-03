package com.nagpurproperty.NagpurProperty.DTO.WorkerDto;

import com.nagpurproperty.NagpurProperty.Entity.enumeration.AttendanceType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkerAttendanceHistoryDTO {

    private Long attendanceId;
    private LocalDate date;
    private AttendanceType attendanceType;
    private Double dayFactor;
    private Double earnedAmount;
}