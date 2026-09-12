package com.nagpurproperty.NagpurProperty.Repository;


import com.nagpurproperty.NagpurProperty.DTO.TaskDto.HeadCreatedTaskWithHeadNameResponse;
import com.nagpurproperty.NagpurProperty.DTO.TaskDto.TaskAssignInfoResponse;
import com.nagpurproperty.NagpurProperty.Entity.Task;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.AssigneeType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskCreatorType;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {


  //  List<Task> findAllByCreatorIdAndTaskCreatorTypeAndAssignments_StatusNot(Long creatorId, TaskCreatorType taskCreatorType,TaskStatus taskStatus);

    List<Task> findAllByCreatorIdAndTaskCreatorTypeOrderByCreatedAtDesc(Long creatorId, TaskCreatorType taskCreatorType);


    List<Task> findAllByCreatorIdAndTaskCreatorTypeAndAssignments_StatusOrderByCreatedAtDesc(Long creatorId, TaskCreatorType taskCreatorType, TaskStatus taskStatus);

    @Query("Select new com.nagpurproperty.NagpurProperty.DTO.TaskDto.TaskAssignInfoResponse(" +
            "t.taskId,t.taskName,t.taskDescription,t.taskPriority as priority,t.dueDate,t.dueTime,ts.taskAssignmentId," +
            "ts.status as taskStatus," +
            "ts.assignedDate,ts.completedDate) " +
            " From Task t LEFT JOIN t.assignments ts " +
            "Where ts.assignedId  = :assignedId And ts.assigneeType =:assigneeType " +
            "And ts.status <> com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskStatus.REASSIGNED " +
            "Order by t.createdAt DESC")
    List<TaskAssignInfoResponse> findAllByAssignedId(@Param("assignedId") Long assignedId, @Param("assigneeType")AssigneeType assigneeType);


    @Query("Select new com.nagpurproperty.NagpurProperty.DTO.TaskDto.TaskAssignInfoResponse(" +
            "t.taskId,t.taskName,t.taskDescription,t.taskPriority as priority,t.dueDate,t.dueTime,ts.taskAssignmentId," +
            "ts.status as taskStatus," +
            "ts.assignedDate,ts.completedDate) " +
            " From Task t LEFT JOIN t.assignments ts " +
            "Where ts.assignedId  = :assignedId And ts.assigneeType =:assigneeType" +
            " And ts.status = :taskStatus " +
            "Order by t.createdAt Desc")
    List<TaskAssignInfoResponse> findAllByAssinedIdAndStatus(@Param("assignedId")Long assignedId,@Param("assigneeType")AssigneeType assigneeType,
                                                             @Param("taskStatus")TaskStatus taskStatus);

//    @Query("Select new com.nagpurproperty.NagpurProperty.DTO.TaskDto.HeadCreatedTaskWithHeadNameResponse(" +
//            "t.taskId,t.taskName,t.taskDescription,t.taskPriority as priority,t.dueDate," +
//            "ts.status as taskStatus,ts.delayReason," +
//            "ts.assignedDate,ts.completedDate,h.name) " +
//            " From Task t " +
//            "LEFT JOIN TaskAssignee ta ON ta.task.taskId = t.taskId LEFT JOIN Head h On t.creatorId=h.headId Where t.taskCreatorType =:TaskCreatorType.HEAD ")
//    List<HeadCreatedTaskWithHeadNameResponse> findAllHeadCreatedTaskWithHeadNameInResponse();

    @Query("""
    SELECT new com.nagpurproperty.NagpurProperty.DTO.TaskDto.HeadCreatedTaskWithHeadNameResponse(
        t.taskId,
        t.taskName,
        t.taskDescription,
        t.taskPriority,
        t.dueDate,
        t.dueTime,
        h.name,
        t.createdAt
    )
    FROM Task t
    LEFT JOIN Head h ON t.creatorId = h.headId
    WHERE t.taskCreatorType = com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskCreatorType.HEAD
    Order by t.createdAt Desc
    """)
    List<HeadCreatedTaskWithHeadNameResponse> findAllHeadCreatedTaskWithHeadNameInResponse();


    @Query("""
    SELECT new com.nagpurproperty.NagpurProperty.DTO.TaskDto.HeadCreatedTaskWithHeadNameResponse(
        t.taskId,
        t.taskName,
        t.taskDescription,
        t.taskPriority,
        t.dueDate,
        t.dueTime,
        a.name,
        t.createdAt
    )
    FROM Task t
    LEFT JOIN Admin a ON t.creatorId = a.id
    WHERE t.taskCreatorType = com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskCreatorType.ADMIN
    Order by t.createdAt Desc
    """)
    List<HeadCreatedTaskWithHeadNameResponse> findAllAdminCreatedTaskWithHeadNameInResponse();


    @Query("""
    SELECT DISTINCT new com.nagpurproperty.NagpurProperty.DTO.TaskDto.HeadCreatedTaskWithHeadNameResponse(
        t.taskId,
        t.taskName,
        t.taskDescription,
        t.taskPriority,
        t.dueDate,
        t.dueTime,
        h.name,
        t.createdAt
    )
    FROM Task t
    LEFT JOIN t.assignments ta
    LEFT JOIN Head h ON t.creatorId = h.headId
    WHERE t.taskCreatorType = com.nagpurproperty.NagpurProperty.Entity.enumeration.TaskCreatorType.HEAD And ta.status = :taskStatus
    Order by t.createdAt Desc
    """)
    List<HeadCreatedTaskWithHeadNameResponse> findAllHeadCreatedTaskWithTaskStatus(@Param("taskStatus")TaskStatus taskStatus);

}