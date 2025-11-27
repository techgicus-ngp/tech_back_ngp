package com.nagpurproperty.NagpurProperty.Repository;


import com.nagpurproperty.NagpurProperty.Entity.Advocate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdvocateRepository extends JpaRepository<Advocate,Long> {

    List<Advocate> findAllByIsActive(Boolean advocateStatus);

    boolean existsByAdvocateNameIgnoreCaseAndPhone(String name,String phoneNumber);

}
