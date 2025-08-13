package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.LeadLog;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface LeadLogRespository extends JpaRepository<LeadLog,Long> {


    List<LeadLog> findByLogDate(LocalDate logDate); // ✅ Match the field name exactly

   // void deleteByLeadId(Long id);
    @Transactional
    @Modifying
    @Query("DELETE FROM LeadLog l WHERE l.lead.id = :leadId")
    void deleteByLeadId(@Param("leadId") Long leadId);

}
