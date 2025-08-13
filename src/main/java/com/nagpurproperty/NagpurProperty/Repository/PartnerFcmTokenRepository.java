package com.nagpurproperty.NagpurProperty.Repository;


import com.nagpurproperty.NagpurProperty.Entity.Partner;
import com.nagpurproperty.NagpurProperty.Entity.PartnerFcmToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PartnerFcmTokenRepository extends JpaRepository<PartnerFcmToken,Long> {
    Optional<PartnerFcmToken> findByFcmTokenAndPartner(String fcmToken, Partner partner);
    void deleteByFcmToken(String fcmToken);

    List<PartnerFcmToken> findByPartner_Email(String email);
}