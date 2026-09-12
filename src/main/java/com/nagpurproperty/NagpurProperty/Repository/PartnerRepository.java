package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Accountant;
import com.nagpurproperty.NagpurProperty.Entity.Partner;
import com.nagpurproperty.NagpurProperty.Entity.enumeration.PartnerStatus;
import io.micrometer.observation.ObservationFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PartnerRepository extends JpaRepository<Partner,Long> {

    Optional<Partner> findByEmail(String email);

    List<Partner> findByPartnerStatus(PartnerStatus partnerStatus);

    Optional<Partner> findByEmailIgnoreCase(String email);

//    @Query(value = "SELECT COUNT(*) > 0 FROM USER_ROLE WHERE USER_ID = :email", nativeQuery = true)
//    Long existsByUserEmailInUserRole(@Param("email") String email);

    @Query(value = "SELECT COUNT(*) FROM user_role WHERE user_id = :email", nativeQuery = true)
    int existsByUserEmailInUserRole(@Param("email") String email);
    Optional<Partner> findByResetToken(String resetToken);}