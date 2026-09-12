package com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.request;

import java.time.LocalDate;
import java.util.List;

public class MarkedEmpAttendanceRequest {
    private Long departmentId;
    private LocalDate attendanceDate;
    private List<MarkedAttendanceEmpDetails> attendanceEmpDetails;

    public MarkedEmpAttendanceRequest(Long departmentId, LocalDate attendanceDate, List<MarkedAttendanceEmpDetails> attendanceEmpDetails) {
        this.departmentId = departmentId;
        this.attendanceDate = attendanceDate;
        this.attendanceEmpDetails = attendanceEmpDetails;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public List<MarkedAttendanceEmpDetails> getAttendanceEmpDetails() {
        return attendanceEmpDetails;
    }

    public void setAttendanceEmpDetails(List<MarkedAttendanceEmpDetails> attendanceEmpDetails) {
        this.attendanceEmpDetails = attendanceEmpDetails;
    }
}