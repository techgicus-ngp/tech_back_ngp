package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification,Long> {

    Integer countByOwnerIdAndOwnerTypeAndIsReadFalse(Long userId,String userType);

    List<Notification> findAllByOwnerIdAndOwnerTypeOrderBySentAtDesc(Long userId, String userType);

    void deleteAllByLeadId(Long leadId);

    boolean existsByOwnerIdAndOwnerTypeAndMachineId(Long userId, String role, Long machineId);
}