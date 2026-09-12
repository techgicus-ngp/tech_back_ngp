package com.nagpurproperty.NagpurProperty.Repository;


import com.nagpurproperty.NagpurProperty.Entity.TaskAssignment;
import com.nagpurproperty.NagpurProperty.Entity.TaskAssignmentDelayHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskAssignmentDelayHistoryRepository extends JpaRepository<TaskAssignmentDelayHistory,Long> {

    List<TaskAssignmentDelayHistory> findAllByTaskAssignment(TaskAssignment taskAssignment);
}
