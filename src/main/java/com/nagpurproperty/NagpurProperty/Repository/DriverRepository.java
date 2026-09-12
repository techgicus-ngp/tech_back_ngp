package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Accountant;
import com.nagpurproperty.NagpurProperty.Entity.Driver;
import io.micrometer.observation.ObservationFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface DriverRepository extends JpaRepository<Driver,Long> {

    @Query(value = "SELECT COUNT(*) FROM user_role WHERE user_id = :email", nativeQuery = true)
    int existsByUserEmailInUserRole(@Param("email") String email);

    Optional<Driver> findByEmail(String email);

    Optional<Driver> findByResetToken(String resetToken);
}
