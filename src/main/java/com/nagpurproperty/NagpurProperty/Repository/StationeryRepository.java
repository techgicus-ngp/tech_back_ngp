package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.Stationery;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface StationeryRepository extends JpaRepository<Stationery, Long> {
//    Optional<Stationery> findByProduct(String product);

}
