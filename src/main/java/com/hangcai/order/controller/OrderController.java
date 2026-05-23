package com.hangcai.order.controller;

import com.hangcai.common.result.Result;
import com.hangcai.common.util.SecurityUtil;
import com.hangcai.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/list")
    public Result<?> list(@RequestParam(required = false) String status,
                          @RequestParam(defaultValue = "1") int page,
                          @RequestParam(defaultValue = "10") int pageSize) {
        String userId = SecurityUtil.getCurrentUserId();
        return Result.ok(orderService.getList(userId, status, page, pageSize));
    }

    @GetMapping("/detail/{id}")
    public Result<?> detail(@PathVariable String id) {
        return Result.ok(orderService.getDetail(id));
    }
}
