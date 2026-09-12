package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Lead;
import com.nagpurproperty.NagpurProperty.Entity.Project;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.LeadCreatorType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LeadRespository extends JpaRepository<Lead,Long> {
    List<Lead> findByProjectId(Long projectId);


    List<Lead> findAllByCreatorIdAndCreatorTypeAndProject(Long userId, LeadCreatorType userRole, Project project);
    List<Lead> findAllByCreatorIdAndCreatorTypeAndLeadLogs_LogDate(Long creatorId, LeadCreatorType leadCreatorType, LocalDate date);
}
