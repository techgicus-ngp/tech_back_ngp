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
        a.delayReason,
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
        a.delayReason,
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
        a.delayReason,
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

}