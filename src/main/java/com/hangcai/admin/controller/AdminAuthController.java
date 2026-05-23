package com.hangcai.admin.controller;

import com.hangcai.admin.dto.AdminLoginDTO;
import com.hangcai.admin.dto.AdminLoginVO;
import com.hangcai.admin.service.AdminAuthService;
import com.hangcai.common.result.Result;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/api/auth")
@RequiredArgsConstructor
public class AdminAuthController {

    private final AdminAuthService adminAuthService;

    @PostMapping("/login")
    public Result<AdminLoginVO> login(@Valid @RequestBody AdminLoginDTO dto) {
        return adminAuthService.login(dto);
    }
}
