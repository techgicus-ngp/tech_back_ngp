package com.nagpurproperty.NagpurProperty.Repository;


import com.nagpurproperty.NagpurProperty.Entity.LocationPoint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LocationPointRepository extends JpaRepository<LocationPoint,Long> {


    @Query("SELECT p FROM LocationPoint p WHERE p.session.id = :sessionId " +
                  "ORDER BY p.capturedAt ASC")
    List<LocationPoint> findBySessionIdOrderByCapturedAt(Long sessionId);

    @Query("SELECT COUNT(p) FROM LocationPoint p WHERE p.session.id = :sessionId")
    long countBySessionId(Long sessionId);

    Optional<LocationPoint>
    findTopBySessionIdOrderByCapturedAtDesc(Long sessionId);

}
