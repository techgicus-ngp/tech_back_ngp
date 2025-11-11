package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.DailyMaterial;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
public interface DailyMaterialRepository extends JpaRepository<DailyMaterial,Long> {

    Page<DailyMaterial> findByEngineerName(String username, Pageable pageable);
}
