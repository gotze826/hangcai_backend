package com.hangcai.admin.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hangcai.admin.dto.AdminLoginDTO;
import com.hangcai.admin.dto.AdminLoginVO;
import com.hangcai.admin.entity.HcAdminUser;
import com.hangcai.admin.mapper.HcAdminUserMapper;
import com.hangcai.admin.service.AdminAuthService;
import com.hangcai.common.exception.BizException;
import com.hangcai.common.result.Result;
import com.hangcai.common.util.JwtUtil;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AdminAuthServiceImpl implements AdminAuthService {

    private final HcAdminUserMapper adminMapper;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @Value("${hangcai.admin.default-password}")
    private String defaultPassword;

    @PostConstruct
    public void ensureDefaultAdmin() {
        Long count = adminMapper.selectCount(
                new LambdaQueryWrapper<HcAdminUser>().eq(HcAdminUser::getUsername, "admin"));
        if (count == 0) {
            HcAdminUser admin = new HcAdminUser();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode(defaultPassword));
            admin.setName("超级管理员");
            admin.setRole("super_admin");
            adminMapper.insert(admin);
        }
    }

    @Override
    public Result<AdminLoginVO> login(AdminLoginDTO dto) {
        HcAdminUser admin = adminMapper.selectOne(
                new LambdaQueryWrapper<HcAdminUser>().eq(HcAdminUser::getUsername, dto.username()));
        if (admin == null || !passwordEncoder.matches(dto.password(), admin.getPassword())) {
            throw new BizException(401, "用户名或密码错误");
        }
        String token = jwtUtil.createToken(admin.getId(), "admin");
        return Result.ok(new AdminLoginVO(token, admin.getUsername(), admin.getName(), admin.getRole()));
    }
}
