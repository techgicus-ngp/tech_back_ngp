package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.DeviceToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface DeviceTokenRepository extends JpaRepository<DeviceToken,Long> {

    // check if a token alredy exits
    boolean existsByFcmTokenAndOwnerIdAndOwnerType(String fcmToken,Long ownerId,String ownerType);

    List<DeviceToken> findByOwnerIdAndOwnerType(Long ownerId,String ownerType);


    @Query("""
    SELECT dt FROM DeviceToken dt
    JOIN EmployeeRegister e ON e.employeeId = dt.ownerId
    WHERE dt.ownerType = 'EMPLOYEE'
    AND e.employeeStatus = 'WORKING'
    AND dt.fcmToken IS NOT NULL
""")
    List<DeviceToken> findActiveEmployeeTokens();

}