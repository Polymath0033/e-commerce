package com.ecommerce.productservice.dto;


import jakarta.validation.constraints.NotBlank;

/**
 * @author Yusuf Olosan
 * @role software engineer
 * @createdOn 31 Sun Aug, 2025
 */

public class ApproveProductCommand {
    @NotBlank
    private String productId;
    @NotBlank
    private String approvedBy;
    private String approveNotes;
    private String correlationId;
}
