package com.hangcai.consult.dto;

import jakarta.validation.constraints.NotBlank;

public record ConsultBookDTO(
        @NotBlank String name,
        @NotBlank String phone,
        String company,
        @NotBlank String topic,
        String desc
) {}
