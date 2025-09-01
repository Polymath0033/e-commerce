package com.ecommerce.productservice.model;


import com.ecommerce.productservice.enums.VendorStatus;
import com.ecommerce.productservice.enums.VendorType;
import jakarta.persistence.Id;
import lombok.*;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;

/**
 * @author Yusuf Olosan
 * @role software engineer
 * @createdOn 31 Sun Aug, 2025
 */

@Document(collation = "product_search")
@CompoundIndex(def = "{'categoryId': 1 'vendor.id': 1}")
@CompoundIndex(def = "{'brand':1,'minPrice': 1}")
@CompoundIndex(def = "{'tags': 1, 'inStock': 1}")
@CompoundIndex(def = "{'vendor.rating': -1,'averageRating': -1}")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductSearchDocument {
    @Id
    private String id;

    private String name;
    private String description;
    private String brand;
    private String categoryId;
    private String categoryName;
    private String categoryPath;
    private VendorInfo vendor;
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
    private List<String> tags;
    private Map<String, Object> attributes;
    private Double averageRating;
    private Integer reviewsCount;
    private Map<String,Integer> ratingDistribution;
    private Integer totalStock;
    private boolean inStock;
    private String availabilityStatus;
    private Long viewCount;
    private Long purchaseCount;
    private Double conversionRate;
    private List<String> availableRegions;
    private List<String> shippingMethods;
    private Instant createdAt;
    private Instant lastUpdated;
    private Instant lastPurchased;
    private List<VariantInfo> variants;
    private List<String> imageUrls;
    private String searchKeywords;
    private List<String> searchSuggestions;




    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class VendorInfo {
        private String id;
        private String name;
        private String vendorCode;
        private VendorType type;
        private VendorStatus status;
        private Double rating;
        private Integer totalProducts;
        private boolean verified;
        private String businessLocation;
        private List<String> specialties; // Categories they specialize in
    }
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class VariantInfo {
        private String variantId;
        private String sku;
        private BigDecimal price;
        private BigDecimal compareAtPrice;
        private Map<String, String> attributes;
        private Integer stock;
        private List<String> imageUrls;
        private boolean available;
        private String shippingClass;
    }
}
