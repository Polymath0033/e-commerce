package com.ecommerce.productservice.model;

import com.ecommerce.productservice.enums.VendorStatus;
import com.ecommerce.productservice.enums.VendorType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


/**
 * @author Yusuf Olosan
 * @role software engineer
 * @createdOn 31 Sun Aug, 2025
 */
@Entity
@Table(name = "vendors")
public class Vendor {

    @Id
    private String id;
    private String vendorCode;
    @Column(nullable = false)
    private String companyName;

    @Column(nullable = false)
    private String businessEmail;

    private String contactPhone;
    private String website;
    @Embedded
    private Address address;

    @Enumerated(EnumType.STRING)
    private VendorStatus status;

    @Enumerated(EnumType.STRING)
    private VendorType type;

    @Column(name = "commission_rate", precision = 5, scale = 2)
    private BigDecimal commissionRate; // Platform commission percentage

    @Column(name = "rating", precision = 3, scale = 2)
    private BigDecimal rating;

    @Column(name = "total_sales")
    private Long totalSales;

    @Column(name = "joined_date")
    private Instant joinedDate;

    private boolean verified;
    private Instant createdAt;
    private Instant updatedAt;
    @OneToMany(mappedBy = "vendor",cascade = CascadeType.ALL)
    private List<Products> product = new ArrayList<>();
}