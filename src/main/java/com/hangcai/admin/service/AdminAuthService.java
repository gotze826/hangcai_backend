package com.hangcai.admin.service;

import com.hangcai.admin.dto.AdminLoginDTO;
import com.hangcai.admin.dto.AdminLoginVO;
import com.hangcai.common.result.Result;

public interface AdminAuthService {
    Result<AdminLoginVO> login(AdminLoginDTO dto);
}
