package com.ecommerce.productservice.dto;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author Yusuf Olosan
 * @role software engineer
 * @createdOn 31 Sun Aug, 2025
 */

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CreateProductCommand {
    @NotBlank
    private String name;

    @NotBlank
    private String description;

    @NotBlank
    private String brand;

    @NotBlank
    private String categoryId;

    @NotBlank
    private String vendorId;
    @NotNull
    @DecimalMin("0.0")
    private BigDecimal basePrice;

    private Set<String> tags;
    private Map<String, String> attributes;
    private List<CreateVariantCommand> variants;
    private List<String> imageUrls;


    private String seoTitle;
    private String seoDescription;
    private String seoKeywords;


    private List<String> availableRegions;
    private List<String> shippingMethods;

    private String correlationId;
    private String requestedBy;
}
