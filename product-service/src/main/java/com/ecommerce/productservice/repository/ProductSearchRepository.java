package com.ecommerce.productservice.repository;


import com.ecommerce.productservice.enums.VendorType;
import com.ecommerce.productservice.model.ProductSearchDocument;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Yusuf Olosan
 * @role software engineer
 * @createdOn 31 Sun Aug, 2025
 */

@Repository
public interface ProductSearchRepository extends MongoRepository<ProductSearchDocument,String> {
    List<ProductSearchDocument> findByNameContainingIgnoreCase(String name);
    List<ProductSearchDocument> findByCategoryIdAndInStockTrue(String categoryId, Pageable pageable);
    List<ProductSearchDocument> findByBrandIgnoreCase(String brandId);


    Page<ProductSearchDocument> findByVendorIdAndInStockTrue(String vendorId, Pageable pageable);
    List<ProductSearchDocument> findByVendorTypeAndInStockTrue(VendorType vendorType);
    Page<ProductSearchDocument> findByVendorVerifiedTrueAndInStockTrue(Pageable pageable);

    @Query("{'minPrice': {$gte: ?0}, 'maxPrice': {$lt: ?1},'inStock': true}")
    Page<ProductSearchDocument> findByRangeAndInStock(BigDecimal minPrice,BigDecimal maxPrice,
                                                      Pageable pageable);

    @Query("{'vendor.rating': {$gte: ?0}, 'averageRating' : {$gte: ?1},'inStock': true}")
    List<ProductSearchDocument> findByVendorRatingAndProductRating(Double minVendorRating,Double minPriceRating);
    List<ProductSearchDocument> findByAvailableRegionsContaining(String region);
    List<ProductSearchDocument> findTop20ByInStockTrueOrderByPurchaseCountDesc();
    List<ProductSearchDocument> findByAverageRatingGreaterThanEqualAndReviewsCountGreaterThanEqual(
            Double minRating, Integer minReviews, Pageable pageable);
    @Query("{ '$text': {'$search': ?0},'inStock': true }")
    List<ProductSearchDocument> searchByText(String searchText);

}
