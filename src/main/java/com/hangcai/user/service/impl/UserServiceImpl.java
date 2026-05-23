package com.hangcai.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hangcai.common.exception.BizException;
import com.hangcai.common.result.Result;
import com.hangcai.common.util.JwtUtil;
import com.hangcai.user.dto.UpdateUserDTO;
import com.hangcai.user.dto.UserVO;
import com.hangcai.user.dto.WxLoginDTO;
import com.hangcai.user.entity.HcUser;
import com.hangcai.user.mapper.HcUserMapper;
import com.hangcai.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final HcUserMapper userMapper;
    private final JwtUtil jwtUtil;

    @Override
    public Result<Map<String, Object>> wxLogin(WxLoginDTO dto) {
        String mockOpenid = "mock_openid_" + dto.code();

        HcUser user = userMapper.selectOne(
                new LambdaQueryWrapper<HcUser>().eq(HcUser::getOpenid, mockOpenid));

        if (user == null) {
            user = new HcUser();
            user.setOpenid(mockOpenid);
            user.setName("微信用户");
            user.setRole("user");
            user.setStatus("enabled");
            userMapper.insert(user);
        }

        if (!"enabled".equals(user.getStatus())) {
            throw new BizException(403, "账号已被禁用");
        }

        String token = jwtUtil.createToken(user.getId(), user.getRole());
        UserVO vo = toVO(user);

        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("userInfo", vo);
        return Result.ok(data);
    }

    @Override
    public Result<UserVO> getUserInfo(String userId) {
        HcUser user = userMapper.selectById(userId);
        if (user == null) {
            throw new BizException(404, "用户不存在");
        }
        return Result.ok(toVO(user));
    }

    @Override
    public Result<UserVO> updateUserInfo(String userId, UpdateUserDTO dto) {
        HcUser user = userMapper.selectById(userId);
        if (user == null) {
            throw new BizException(404, "用户不存在");
        }

        if (dto.name() != null) {
            user.setName(dto.name());
        }
        if (dto.phone() != null) {
            user.setPhone(dto.phone());
        }
        if (dto.company() != null) {
            user.setCompany(dto.company());
        }
        userMapper.updateById(user);

        return Result.ok(toVO(user));
    }

    private UserVO toVO(HcUser user) {
        return new UserVO(
                user.getId(),
                user.getName(),
                user.getAvatar(),
                user.getPhone(),
                user.getCompany(),
                user.getRole(),
                user.getCertType()
        );
    }
}
