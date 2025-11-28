package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.WorkerAttendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WorkerAttendanceRepository extends JpaRepository<WorkerAttendance, Long> {
    List<WorkerAttendance> findByWorkerId(Long workerId);
}