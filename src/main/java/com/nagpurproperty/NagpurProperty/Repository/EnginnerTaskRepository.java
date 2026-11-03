package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.EnginnerTask;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;


@Repository
public interface EnginnerTaskRepository extends JpaRepository<EnginnerTask,Long> {

    List<EnginnerTask> findByAssignedTo_Id(Long engineerId);

    Optional<EnginnerTask> findByIdAndAssignedTo_Id(
            Long taskId,
            Long engineerId
    );
}
