package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Accountant;
import com.nagpurproperty.NagpurProperty.Entity.Engineer;
import io.micrometer.observation.ObservationFilter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EngineerRepository extends JpaRepository<Engineer,Long> {
    Optional<Engineer> findByEmail(String email);

//    @Query(value = "SELECT COUNT(*) > 0 FROM USER_ROLE WHERE USER_ID = :email", nativeQuery = true)
//    Long existsByUserEmailInUserRole(@Param("email") String email);

    @Query(value = "SELECT COUNT(*) FROM user_role WHERE user_id = :email", nativeQuery = true)
    int existsByUserEmailInUserRole(@Param("email") String email);

    Optional<Engineer> findByResetToken(String resetToken);
}
