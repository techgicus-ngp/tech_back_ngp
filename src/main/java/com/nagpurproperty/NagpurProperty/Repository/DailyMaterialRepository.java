package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.DailyMaterial;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DailyMaterialRepository extends JpaRepository<DailyMaterial,Long> {

    Page<DailyMaterial> findByEngineerName(String username, Pageable pageable);

    @Query("""
            SELECT dm
            FROM DailyMaterial dm
            WHERE dm.vendor.id = :vendorId
            AND (:siteName IS NULL
            OR LOWER(dm.siteName) = LOWER(:siteName))
            """)
    Page<DailyMaterial> findVendorSiteWiseMaterials(
            @Param("vendorId") Long vendorId,
            @Param("siteName") String siteName,
            Pageable pageable
    );}
