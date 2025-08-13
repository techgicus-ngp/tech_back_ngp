package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Partner;
import com.nagpurproperty.NagpurProperty.Entity.PartnerNotification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface PartnerNotificationRepository extends JpaRepository<PartnerNotification,Long> {

    Integer countByPartnerAndIsReadFalse(Partner partner);

    List<PartnerNotification> findByPartnerOrderBySentAtDesc(Partner partner);
}