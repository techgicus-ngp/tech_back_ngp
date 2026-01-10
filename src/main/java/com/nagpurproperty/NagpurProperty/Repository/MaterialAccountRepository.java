package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.MaterialAccount;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface MaterialAccountRepository extends JpaRepository<MaterialAccount,Long> {
    Optional<MaterialAccount> findFirstByOrderByMaterialAccountIdAsc();

    Optional<MaterialAccount> findByVendorName(String vendorName);
}
