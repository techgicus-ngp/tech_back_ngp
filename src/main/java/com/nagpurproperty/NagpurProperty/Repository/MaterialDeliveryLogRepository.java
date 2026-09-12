package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.MaterialDeliveryLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MaterialDeliveryLogRepository extends JpaRepository<MaterialDeliveryLog, Long> {
    List<MaterialDeliveryLog> findByOrderItemId(Long orderItemId);
}
