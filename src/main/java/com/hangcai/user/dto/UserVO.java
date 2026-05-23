package com.hangcai.user.dto;

public record UserVO(
        String uid,
        String name,
        String avatar,
        String phone,
        String company,
        String role,
        String certType
) {
}
