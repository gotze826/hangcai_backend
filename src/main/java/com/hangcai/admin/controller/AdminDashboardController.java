package com.hangcai.admin.controller;

import com.hangcai.common.result.Result;
import com.hangcai.consult.mapper.HcConsultBookingMapper;
import com.hangcai.news.mapper.HcNewsMapper;
import com.hangcai.order.mapper.HcOrderMapper;
import com.hangcai.user.mapper.HcUserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/admin/api/dashboard")
@RequiredArgsConstructor
public class AdminDashboardController {

    private final HcUserMapper userMapper;
    private final HcOrderMapper orderMapper;
    private final HcNewsMapper newsMapper;
    private final HcConsultBookingMapper consultMapper;

    @GetMapping
    public Result<Map<String, Object>> overview() {
        return Result.ok(Map.of(
                "userCount", userMapper.selectCount(null),
                "orderCount", orderMapper.selectCount(null),
                "newsCount", newsMapper.selectCount(null),
                "consultCount", consultMapper.selectCount(null)
        ));
    }
}
