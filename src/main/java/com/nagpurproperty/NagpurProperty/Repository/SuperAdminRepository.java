package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.SuperAdmin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface SuperAdminRepository extends JpaRepository<SuperAdmin,Long> {

    @Query(value = "SELECT COUNT(*) FROM user_role WHERE user_id = :email", nativeQuery = true)
    int existsByUserEmailInUserRole(@Param("email") String email);

    Optional<SuperAdmin> findByEmail(String email);
}
