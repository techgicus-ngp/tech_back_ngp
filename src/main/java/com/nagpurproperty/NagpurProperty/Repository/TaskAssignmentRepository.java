//package com.nagpurproperty.NagpurProperty.Repository;
//
//import com.nagpurproperty.NagpurProperty.DTO.TaskDto.AssigneeInfo;
//import com.nagpurproperty.NagpurProperty.Entity.TaskAssignment;
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//import org.springframework.stereotype.Repository;
//
//import java.util.List;
//
//@Repository
//public interface TaskAssignmentRepository extends JpaRepository<TaskAssignment,Long> {
//
//    @Query("""
//    SELECT new com.nagpurproperty.NagpurProperty.DTO.TaskDto.AssigneeInfo(
//        a.assignedId,
//        a.assigneeType,
//        CASE
//            WHEN a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.EMPLOYEE THEN e.employeeName
//            ELSE h.name
//        END,
//        CASE
//            WHEN a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.EMPLOYEE THEN e.emailId
//            ELSE h.emailId
//        END,
//        a.status as taskStatus,
//        a.delayReason,
//        a.assignedDate,
//        a.completedDate
//    )
//    FROM TaskAssignment a
//    LEFT JOIN EmployeeRegister e ON e.id = a.assignedId AND a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.EMPLOYEE
//    LEFT JOIN Head h ON h.id = a.assignedId AND a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.HEAD
//    WHERE a.task.taskId = :taskId
//""")
//    List<AssigneeInfo> findAssigneeInfoByTaskId(@Param("taskId") Long taskId);
//
//
//}


package com.nagpurproperty.NagpurProperty.Repository;


import com.nagpurproperty.NagpurProperty.DTO.TaskDto.AssigneeInfo;
import com.nagpurproperty.NagpurProperty.DTO.TaskDto.EmployeeTaskSummary;
import com.nagpurproperty.NagpurProperty.DTO.TaskDto.EmployeeTaskSummaryInterface;
import com.nagpurproperty.NagpurProperty.DTO.TaskDto.HeadTaskSummaryInterface;
import com.nagpurproperty.NagpurProperty.Entity.TaskAssignment;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskAssignmentRepository extends JpaRepository<TaskAssignment,Long> {

    @Query("""
    SELECT new com.nagpurproperty.NagpurProperty.DTO.TaskDto.AssigneeInfo(
        a.taskAssignmentId as taskAssignedId,
        a.assignedId,
        a.assigneeType,
        CASE 
            WHEN a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.EMPLOYEE THEN e.employeeName
            ELSE h.name
        END,
        CASE 
            WHEN a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.EMPLOYEE THEN e.emailId
            ELSE h.emailId
        END,
        a.status as taskStatus,
        a.assignedDate,
        a.completedDate,
        a.replacedTaskAssignmentId
    )
    FROM TaskAssignment a
    LEFT JOIN EmployeeRegister e ON e.id = a.assignedId AND a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.EMPLOYEE
    LEFT JOIN Head h ON h.id = a.assignedId AND a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.HEAD
    WHERE a.task.taskId = :taskId
     AND a.status <> com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus.REASSIGNED
""")
    List<AssigneeInfo> findAssigneeInfoByTaskId(@Param("taskId") Long taskId);



    @Query("""
    SELECT new com.nagpurproperty.NagpurProperty.DTO.TaskDto.AssigneeInfo(
        a.taskAssignmentId as taskAssignedId,
        a.assignedId,
        a.assigneeType,
        CASE 
            WHEN a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.EMPLOYEE THEN e.employeeName
            ELSE h.name
        END,
        CASE 
            WHEN a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.EMPLOYEE THEN e.emailId
            ELSE h.emailId
        END,
        a.status as taskStatus,
        a.assignedDate,
        a.completedDate,
        a.replacedTaskAssignmentId
    )
    FROM TaskAssignment a
    LEFT JOIN EmployeeRegister e ON e.id = a.assignedId AND a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.EMPLOYEE
    LEFT JOIN Head h ON h.id = a.assignedId AND a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.HEAD
    WHERE a.task.taskId = :taskId And a.status = :taskStatus
""")
    List<AssigneeInfo> findAssigneeInfoByTaskIdAndTaskStatus(@Param("taskId")Long taskId, @Param("taskStatus")TaskStatus taskStatus);


    @Query("""
    SELECT new com.nagpurproperty.NagpurProperty.DTO.TaskDto.AssigneeInfo(
        a.taskAssignmentId as taskAssignedId,
        a.assignedId,
        a.assigneeType,
        CASE 
            WHEN a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.EMPLOYEE THEN e.employeeName
            ELSE h.name
        END,
        CASE 
            WHEN a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.EMPLOYEE THEN e.emailId
            ELSE h.emailId
        END,
        a.status as taskStatus,
        a.assignedDate,
        a.completedDate,
        a.replacedTaskAssignmentId
    )
    FROM TaskAssignment a
    LEFT JOIN EmployeeRegister e ON e.id = a.assignedId AND a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.EMPLOYEE
    LEFT JOIN Head h ON h.id = a.assignedId AND a.assigneeType = com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType.HEAD
    WHERE a.taskAssignmentId =:taskAssignmentId
     """)
    AssigneeInfo findAssigneeInfoByTaskAssignmentId(@Param("taskAssignmentId")Long taskAssignmentId);



    @Query(value = """
    SELECT 
        e.employee_id AS employeeId,
        e.email_id AS emailId,
        e.employee_name AS employeeName,
        e.employee_zone AS employeeZone,
        e.employee_status AS employeeStatus,
        SUM(CASE WHEN ta.assignee_type = 'Employee' THEN 1 ELSE 0 END) AS assignedTaskCount,
        SUM(CASE WHEN ta.assignee_type = 'Employee' AND UPPER(TRIM(ta.status)) = 'COMPLETED' THEN 1 ELSE 0 END) AS completedTaskCount,
        SUM(CASE WHEN ta.assignee_type = 'Employee' AND UPPER(TRIM(ta.status)) = 'PENDING' THEN 1 ELSE 0 END) AS pendingTaskCount,
        SUM(CASE WHEN ta.assignee_type = 'Employee' AND UPPER(TRIM(ta.status)) = 'IN_PROGRESS' THEN 1 ELSE 0 END) AS progressTaskCount,
        SUM(CASE WHEN ta.assignee_type = 'Employee' AND UPPER(TRIM(ta.status)) = 'REASSIGNED' THEN 1 ELSE 0 END) AS reassignedTaskCount
    FROM employee_register e
    LEFT JOIN task_assignment ta ON ta.assigned_id = e.employee_id
    GROUP BY e.employee_id, e.email_id, e.employee_name, e.employee_status
    ORDER BY CASE WHEN  e.employee_status='WORKING' THEN 1 ELSE 2 END, e.employee_name
""", nativeQuery = true)
    List<EmployeeTaskSummaryInterface> getEmployeeTaskSummary();


    @Query(value = """
    SELECT 
        e.employee_id AS employeeId,
        e.email_id AS emailId,
        e.employee_name AS employeeName,
        e.employee_zone AS employeeZone,
        e.employee_status AS employeeStatus,
        SUM(CASE WHEN ta.assignee_type = 'Employee' THEN 1 ELSE 0 END) AS assignedTaskCount,
        SUM(CASE WHEN ta.assignee_type = 'Employee' AND UPPER(TRIM(ta.status)) = 'COMPLETED' THEN 1 ELSE 0 END) AS completedTaskCount,
        SUM(CASE WHEN ta.assignee_type = 'Employee' AND UPPER(TRIM(ta.status)) = 'PENDING' THEN 1 ELSE 0 END) AS pendingTaskCount,
        SUM(CASE WHEN ta.assignee_type = 'Employee' AND UPPER(TRIM(ta.status)) = 'IN_PROGRESS' THEN 1 ELSE 0 END) AS progressTaskCount,
        SUM(CASE WHEN ta.assignee_type = 'Employee' AND UPPER(TRIM(ta.status)) = 'REASSIGNED' THEN 1 ELSE 0 END) AS reassignedTaskCount
    FROM employee_register e
    LEFT JOIN task_assignment ta ON ta.assigned_id = e.employee_id
    WHERE e.department_id = :departmentId
    GROUP BY e.employee_id, e.email_id, e.employee_name, e.employee_status
    ORDER BY CASE WHEN  e.employee_status='WORKING' THEN 1 ELSE 2 END, e.employee_name
""", nativeQuery = true)
    List<EmployeeTaskSummaryInterface> getEmployeeTaskSummaryByDepartmentId(@Param("departmentId")Long departmentId);


    @Query(value = """
            SELECT 
            h.head_id AS headId,
            h.name AS name,
            h.email_id AS emailId,
            h.gender AS gender,
            h.phone_number AS phoneNumber,
            h.employee_status AS employeeStatus,
            h.employee_zone AS employeeZone,
             SUM(CASE WHEN ta.assignee_type = 'HEAD' THEN 1 ELSE 0 END) AS assignedTaskCount,
        SUM(CASE WHEN ta.assignee_type = 'HEAD' AND UPPER(TRIM(ta.status)) = 'COMPLETED' THEN 1 ELSE 0 END) AS completedTaskCount,
        SUM(CASE WHEN ta.assignee_type = 'HEAD' AND UPPER(TRIM(ta.status)) = 'PENDING' THEN 1 ELSE 0 END) AS pendingTaskCount,
         SUM(CASE WHEN ta.assignee_type = 'HEAD' AND UPPER(TRIM(ta.status)) = 'IN_PROGRESS' THEN 1 ELSE 0 END) AS progressTaskCount,
        SUM(CASE WHEN ta.assignee_type = 'HEAD' AND UPPER(TRIM(ta.status)) = 'REASSIGNED' THEN 1 ELSE 0 END) AS reassignedTaskCount
        FROM head h
        LEFT JOIN task_assignment ta ON ta.assigned_id = h.head_id
    GROUP BY h.head_id, h.name, h.email_id, h.gender,h.phone_number,h.employee_status,h.employee_zone
    ORDER BY CASE WHEN  h.employee_status='WORKING' THEN 1 ELSE 2 END, h.name
            """,nativeQuery = true)
    List<HeadTaskSummaryInterface> getHeadTaskSummary();



    @Query("SELECT t FROM TaskAssignment t where t.task.taskId = :taskId And t.status <> " +
            "com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus.COMPLETED")
    List<TaskAssignment> findAllEmployeesWhoTaskStatusNotCompleted(@Param("taskId") Long taskId);

}