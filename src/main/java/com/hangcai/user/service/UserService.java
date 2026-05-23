package com.hangcai.user.service;

import com.hangcai.common.result.Result;
import com.hangcai.user.dto.UpdateUserDTO;
import com.hangcai.user.dto.UserVO;
import com.hangcai.user.dto.WxLoginDTO;

import java.util.Map;

public interface UserService {

    Result<Map<String, Object>> wxLogin(WxLoginDTO dto);

    Result<UserVO> getUserInfo(String userId);

    Result<UserVO> updateUserInfo(String userId, UpdateUserDTO dto);
}
