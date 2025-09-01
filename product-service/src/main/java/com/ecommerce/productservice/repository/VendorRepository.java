package com.ecommerce.productservice.repository;

import com.ecommerce.productservice.enums.VendorStatus;
import com.ecommerce.productservice.enums.VendorType;
import com.ecommerce.productservice.model.Vendor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * @author Yusuf Olosan
 * @role software engineer
 * @createdOn 31 Sun Aug, 2025
 */
@Repository
public interface VendorRepository extends JpaRepository<Vendor, String> {
    Optional<Vendor> findByVendorCodeAndStatus(String vendorCode, VendorStatus status);
    List<Vendor> findByStatusAndVerifiedTrue(VendorStatus status);
    Page<Vendor> findByStatusInAndTypeIn(List<VendorStatus> statuses, List<VendorType> types, Pageable pageable);
    @Query("SELECT v FROM Vendor v WHERE v.rating >= :minRating AND v.status = 'ACTIVE' ORDER BY v.rating DESC")
    List<Vendor> findTopRatedVendors(@Param("minRating")BigDecimal minRating, Pageable pageable);
}