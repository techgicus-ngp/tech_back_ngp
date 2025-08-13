package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.SiteStockUsage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SiteStockUsageRepository extends JpaRepository<SiteStockUsage,Long> {

    List<SiteStockUsage> findBySiteNameAndMaterialName(String siteName,String materialName);
    @Query("SELECT SUM(s.usedQty) FROM SiteStockUsage s WHERE s.siteName = :siteName AND s.materialName = :materialName")
    Integer getTotalUsedQtyBySiteAndMaterial(@Param("siteName") String siteName, @Param("materialName") String materialName);

}
