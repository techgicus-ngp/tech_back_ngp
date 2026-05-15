package com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor @NoArgsConstructor
@Getter @Setter
public class AttendanceMarkResponse {
    private Long employeeAttendanceId;
    private Long trackingSessionId;   // null if ABSENT
    private String status;
    private String message;

}
