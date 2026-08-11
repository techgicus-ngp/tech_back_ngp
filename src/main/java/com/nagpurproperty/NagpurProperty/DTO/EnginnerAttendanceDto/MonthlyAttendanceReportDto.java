package com.nagpurproperty.NagpurProperty.DTO.EnginnerAttendanceDto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MonthlyAttendanceReportDto {

    private Long engineerId;
    private String engineerName;
    private String engineerPhNo;


    private Long totalDaysInMonth;
    private Long presentDays;
    private Long absentDays;
    private Long halfDays;
    private Long lateDays;

    private Double attendancePercentage;

    public MonthlyAttendanceReportDto(Long engineerId, String engineerName, String engineerPhNo, Long presentDays, Long absentDays, Long halfDays, Long lateDays) {
        this.engineerId = engineerId;
        this.engineerName = engineerName;
        this.engineerPhNo = engineerPhNo;
        this.presentDays = presentDays;
        this.absentDays = absentDays;
        this.halfDays = halfDays;
        this.lateDays = lateDays;
    }
}
