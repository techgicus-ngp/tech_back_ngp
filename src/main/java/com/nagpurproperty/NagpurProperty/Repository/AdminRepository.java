package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Accountant;
import com.nagpurproperty.NagpurProperty.Entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin,Long> {

    Optional  <Admin> findByEmail(String email);

    Optional<Admin> findByResetToken(String token);


    @Query(value = "SELECT COUNT(*) > 0 FROM USER_ROLE WHERE USER_ID = :email", nativeQuery = true)
    Long existsByUserEmailInUserRole(@Param("email") String email);
}