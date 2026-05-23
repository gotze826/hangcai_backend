package com.hangcai.address.dto;

public record AddressDTO(
        String name,
        String phone,
        String province,
        String city,
        String district,
        String detail,
        boolean isDefault
) {
}
