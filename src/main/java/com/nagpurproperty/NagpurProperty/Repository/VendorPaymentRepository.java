package com.nagpurproperty.NagpurProperty.Repository;

import com.nagpurproperty.NagpurProperty.Entity.VendorPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface VendorPaymentRepository extends JpaRepository<VendorPayment,Long> {
    @Modifying
    @Query("DELETE FROM VendorPayment vp WHERE vp.vendor.id = :vendorId")
    void deleteAllByVendorId(@Param("vendorId") Long vendorId);

    List<VendorPayment> findByVendorId(Long vendorId);

    List<VendorPayment> findBySiteNameOrderByPaymentDateDesc(String siteName);

    List<VendorPayment> findByVendorIdAndSiteNameOrderByPaymentDateDesc(Long vendorId,String siteName);

    @Query("""
            SELECT COALESCE(SUM(vp.amount),0)
            FROM VendorPayment vp
            WHERE vp.vendor.id = :vendorId
            AND (:siteName IS NULL
            OR LOWER(vp.siteName) = LOWER(:siteName))
            """)
    Double getTotalPaidAmount(
            @Param("vendorId") Long vendorId,
            @Param("siteName") String siteName
    );


    // List<VendorPayment> findByVendorId(Long vendorId);
}
