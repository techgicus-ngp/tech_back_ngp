package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.TaskHistory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;

public interface TaskHistoryRepository extends JpaRepository<TaskHistory,Long> {

    List<TaskHistory> findByTask_IdAndActionOrderByChangedAtDesc(
            Long id, String action);

    void deleteByTask_Id(Long taskId);
}
