package com.hangcai.invoice.dto;

import jakarta.validation.constraints.NotBlank;

public record InvoiceApplyDTO(
        @NotBlank String type,
        @NotBlank String title,
        String taxNo,
        @NotBlank String phone,
        String bank,
        String bankAccount,
        @NotBlank String orderId
) {}
