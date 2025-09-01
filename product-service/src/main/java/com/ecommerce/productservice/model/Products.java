package com.ecommerce.productservice.model;


import com.ecommerce.productservice.enums.ProductStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * @author Yusuf Olosan
 * @role software engineer
 * @createdOn 31 Sun Aug, 2025x
 */

@Entity
@Table(name = "products", indexes = {
        @Index(name = "idx_vendor_id", columnList = "vendor_id"),
        @Index(name = "idx_category_vendor", columnList = "category_id, vendor_id"),
        @Index(name = "idx_created_at", columnList = "created_at"),
        @Index(name = "idx_active_vendor", columnList = "active, vendor_id")
})
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Products {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false)
    private String name;
    @Column(length = 2000)
    private String description;
    private String brand;
    @Column(name = "category_id",nullable = false)
    private String categoryId;

    private String vendorId;
    @Column(name = "base_price",precision = 2,scale = 2)
    private BigDecimal basePrice;
    @Enumerated(EnumType.STRING)
    private ProductStatus status;
    @Column(name = "approval_date")
    private Instant approvalDate;
    @Column(name = "approved_by")
    private String approvedBy;

    private boolean active;

    @Column(name = "created_at")
    private Instant createdAt;

    @Column(name = "updated_at")
    private Instant updatedAt;


    @ElementCollection
    @CollectionTable(name = "product_attributes", joinColumns = @JoinColumn(name = "product_id"))
    @MapKeyColumn(name = "attribute_name")
    @Column(name = "attribute_value")
    private Map<String, String> attributes = new HashMap<>();
    @Column(name = "seo_title")
    private String seoTitle;

    @Column(name = "seo_description")
    private String seoDescription;

    @Column(name = "seo_keywords")
    private String seoKeywords;

    @Column(name = "view_count")
    private Long viewCount = 0L;

    @Column(name = "purchase_count")
    private Long purchaseCount = 0L;

    @Column(name = "average_rating", precision = 3, scale = 2)
    private BigDecimal averageRating;

    @Column(name = "review_count")
    private Integer reviewCount = 0;

}
