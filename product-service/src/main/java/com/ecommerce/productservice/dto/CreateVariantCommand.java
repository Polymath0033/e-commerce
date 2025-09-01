package com.ecommerce.productservice.dto;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.util.Map;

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
public class CreateVariantCommand {
    @NotBlank
    private String sku;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal price;

    @DecimalMin("0.0")
    private BigDecimal costPrice;

    private BigDecimal compareAtPrice;

    private Map<String, String> attributes;

    private Integer weightGrams;
    private Integer lengthCm;
    private Integer widthCm;
    private Integer heightCm;

    private String shippingClass;
}
