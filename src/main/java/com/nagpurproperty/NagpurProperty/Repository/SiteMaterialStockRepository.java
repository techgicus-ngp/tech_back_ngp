package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.SiteMaterialStock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SiteMaterialStockRepository extends JpaRepository<SiteMaterialStock,Long> {

    Optional<SiteMaterialStock> findBySiteNameAndMaterialName(String siteName,String materialName);

    List<SiteMaterialStock> findBySiteName(String siteName);

    List<SiteMaterialStock> findBySiteNameIgnoreCase(String siteName);

 //   Optional<SiteMaterialStock> findBySiteNameAndMaterialName1(String siteName, String materialName);

}
