package com.ecommerce.productservice.repository;

import com.ecommerce.productservice.enums.ProductStatus;
import com.ecommerce.productservice.model.Products;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * @author Yusuf Olosan
 * @role software engineer
 * @createdOn 31 Sun Aug, 2025
 */
@Repository
public interface ProductRepository extends JpaRepository<Products, UUID> {
    Page<Products> findByVendorIdAndActiveTrue(String vendorId, Pageable pageable);
    Page<Products> findByVendorIdAndStatus(String vendorId, ProductStatus status, Pageable pageable);
    List<Products> findByVendorIdAndCategoryIdAndActiveTrue(String vendorId, String categoryId);
    List<Products> findByVendorIdAndActiveTrueOrderByCreatedAtDesc(String vendorId, Pageable pageable);
    List<Products> findByVendorIdAndActiveTrueOrderByPurchaseCountDesc(String vendorId, Pageable pageable);
    Long countByActiveTrue();

    Page<Products> findByActiveTrueOrderByPurchaseCountDesc(Pageable pageable);
    List<Products> findTop10ByActiveTrueOrderByAverageRatingDescReviewCountDesc();

    Page<Products> findByStatus(ProductStatus status, Pageable pageable);

    @Query("SELECT p FROM Products p WHERE p.active = true AND p.status = 'APPROVED' AND " +
            "(LOWER(p.name) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(p.description) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(p.brand) LIKE LOWER(CONCAT('%', :searchTerm, '%')))")
    Page<Products> searchProducts(@Param("searchTerm") String searchTerm, Pageable pageable);

    // Analytics queries
    @Query("SELECT COUNT(p) FROM Products p WHERE p.vendorId = :vendorId AND p.status = 'APPROVED'")
    Long countApprovedProductsByVendor(@Param("vendorId") String vendorId);

    @Query("SELECT SUM(p.purchaseCount) FROM Products p WHERE p.vendorId = :vendorId")
    Long getTotalSalesByVendor(@Param("vendorId") String vendorId);

    @Query("SELECT p.vendorId, COUNT(p) FROM Products p WHERE p.active = true GROUP BY p.vendorId")
    List<Object[]> getProductCountByVendor();

}