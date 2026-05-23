package com.hangcai.user.controller;

import com.hangcai.common.result.Result;
import com.hangcai.common.util.SecurityUtil;
import com.hangcai.user.dto.UpdateUserDTO;
import com.hangcai.user.dto.UserVO;
import com.hangcai.user.dto.WxLoginDTO;
import com.hangcai.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/login")
    public Result<Map<String, Object>> wxLogin(@RequestBody WxLoginDTO dto) {
        return userService.wxLogin(dto);
    }

    @GetMapping("/info")
    public Result<UserVO> getUserInfo() {
        String userId = SecurityUtil.getCurrentUserId();
        return userService.getUserInfo(userId);
    }

    @PutMapping("/info")
    public Result<UserVO> updateUserInfo(@RequestBody UpdateUserDTO dto) {
        String userId = SecurityUtil.getCurrentUserId();
        return userService.updateUserInfo(userId, dto);
    }
}
