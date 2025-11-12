package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.AmountReceived;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AmountReceivedRepository extends JpaRepository<AmountReceived, Long> {
    List<AmountReceived> findByStatus(String approved);
}
