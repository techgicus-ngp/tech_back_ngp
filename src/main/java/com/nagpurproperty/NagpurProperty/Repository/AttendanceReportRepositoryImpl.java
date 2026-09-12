package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.DailyAttendanceDto;
import com.nagpurproperty.NagpurProperty.DTO.DepartmentDto.response.MonthlyAttendanceReportDto;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.*;
import java.sql.Date;


@Repository
public class AttendanceReportRepositoryImpl implements AttendanceReportRepository {


    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<MonthlyAttendanceReportDto> getMonthlyAttendanceReport(LocalDate monthStartDate, Long departmentId) {
        String sql = """
            WITH RECURSIVE calendar (attendance_date) AS (
                SELECT DATE(:startDate)
                UNION ALL
                SELECT DATE_ADD(attendance_date, INTERVAL 1 DAY)
                FROM calendar
                WHERE attendance_date < LAST_DAY(:startDate)
            ),
            employees (employee_id, employee_name, designation) AS (
                SELECT e.employee_id, e.employee_name, e.designation
                FROM employee_register e
                WHERE e.department_id = :deptId
                  AND e.employee_status = 'WORKING'
                  AND e.date_of_joining <= LAST_DAY(:startDate)
            ),
            attendance_marked AS (
                SELECT 
                    ea.employee_id,
                    COUNT(DISTINCT s.attendance_date) AS attendance_marked_day
                FROM attendance_session s
                JOIN employee_attendance ea 
                    ON s.attendance_session_id = ea.attendance_session_id
                WHERE s.department_id = :deptId
                  AND s.attendance_date BETWEEN :startDate AND LAST_DAY(:startDate)
                GROUP BY ea.employee_id
            )
            SELECT 
                emp.employee_id,
                emp.employee_name,
                emp.designation,
                cal.attendance_date,
                DAYNAME(cal.attendance_date) AS day_of_week,
                CASE 
                    WHEN DAYOFWEEK(cal.attendance_date) = 1 THEN 'HOLIDAY'
                    WHEN h.date IS NOT NULL THEN 'HOLIDAY'
                    ELSE 'WORKING'
                END AS day_type,
                ea.attendance_status,
                COALESCE(am.attendance_marked_day, 0) AS attendance_marked_day
            FROM 
                calendar cal
            CROSS JOIN 
                employees emp
            LEFT JOIN 
                attendance_session s 
                ON s.attendance_date = cal.attendance_date 
                AND s.department_id = :deptId
            LEFT JOIN 
                employee_attendance ea 
                ON ea.attendance_session_id = s.attendance_session_id 
                AND ea.employee_id = emp.employee_id
            LEFT JOIN 
                holiday h 
                ON cal.attendance_date = h.date
            LEFT JOIN 
                attendance_marked am 
                ON emp.employee_id = am.employee_id
            ORDER BY 
                emp.employee_id, cal.attendance_date
        """;

        Query query = entityManager.createNativeQuery(sql);
        query.setParameter("startDate", monthStartDate);
        query.setParameter("deptId", departmentId);

        @SuppressWarnings("unchecked")
        List<Object[]> results = query.getResultList();

        Map<Long, MonthlyAttendanceReportDto> reportMap = new LinkedHashMap<>();

        for (Object[] row : results) {
            Long empId = ((Number) row[0]).longValue();
            String empName = (String) row[1];
            String designation = (String) row[2];
            LocalDate date = ((Date) row[3]).toLocalDate();
            String day = (String) row[4];
            String dayType = (String) row[5];
            String attendanceStatus = row[6] != null ? (String) row[6] : null;
            Integer attendanceMarkedDay = ((Number) row[7]).intValue();

            MonthlyAttendanceReportDto report = reportMap.computeIfAbsent(empId, id ->
//                    MonthlyAttendanceReportDto.builder()
//                            .employeeId(empId)
//                            .employeeName(empName)
//                            .designation(designation)
//                            .month(monthStartDate.getMonth().toString())
//                            .attendance(new ArrayList<>())
//                            .attendanceMarkedDay(attendanceMarkedDay) // <- set once
//                            .build()
                    {
                        MonthlyAttendanceReportDto monthlyAttendanceReportDto = new MonthlyAttendanceReportDto();
                        monthlyAttendanceReportDto.setEmployeeId(empId);
                        monthlyAttendanceReportDto.setEmployeeName(empName);
                        monthlyAttendanceReportDto.setDesignation(designation);
                        monthlyAttendanceReportDto.setMonth(monthStartDate.getMonth().toString());
                        monthlyAttendanceReportDto.setAttendance(new ArrayList<>());
                        monthlyAttendanceReportDto.setAttendanceMarkedDay(attendanceMarkedDay);
                        return monthlyAttendanceReportDto;
                    }
            );

            report.getAttendance().add(
                    new DailyAttendanceDto(
                            date,
                            day,
                            attendanceStatus,
                            dayType
                    )
            );

        }

        // Calculate totals
        for (MonthlyAttendanceReportDto report : reportMap.values()) {
            int workingDays = 0;
            int presentDays = 0;
            int leaves = 0;

            for (DailyAttendanceDto d : report.getAttendance()) {
                if ("WORKING".equalsIgnoreCase(d.getTypeOfDay())) {
                    workingDays++;
                    if ("PRESENT".equalsIgnoreCase(d.getAttendanceStatus())) {
                        presentDays++;
                    } else if ("ABSENT".equalsIgnoreCase(d.getAttendanceStatus())) {
                        leaves++;
                    }
                }
            }

          //  report.setTotalWorkingDay(workingDays);
            report.setPresentDay(presentDays);
            report.setLeaves(leaves);
        }

        return new ArrayList<>(reportMap.values());
    }
}