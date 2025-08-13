package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.OrderItem;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.OrderItemStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    List<OrderItem> findByMaterialNameAndPurchaseOrder_SiteName(String materialName,String siteName);
@Query("SELECT i FROM OrderItem i WHERE i.purchaseOrder.siteName = :siteName AND i.orderItemStatus IN (com.nagpurproperty.NagpurProperty.Entity.enumeration.OrderItemStatus.DELIVERED, com.nagpurproperty.NagpurProperty.Entity.enumeration.OrderItemStatus.IN_PROGRESS)")
List<OrderItem> findDeliveredItemsBySiteName(@Param("siteName") String siteName);


    List<OrderItem> findByOrderItemStatusIn(List<OrderItemStatus> delivered);

    Optional<Object> findByMaterialName(String materialName);

    <T> Optional<T> findFirstByMaterialName(String materialName);
}
