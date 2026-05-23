package com.hangcai.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hangcai.common.result.PageResult;
import com.hangcai.common.result.Result;
import com.hangcai.order.entity.HcOrder;
import com.hangcai.order.entity.HcOrderItem;
import com.hangcai.order.mapper.HcOrderItemMapper;
import com.hangcai.order.mapper.HcOrderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/api/order")
@RequiredArgsConstructor
public class AdminOrderController {

    private final HcOrderMapper orderMapper;
    private final HcOrderItemMapper orderItemMapper;

    @GetMapping("/list")
    public Result<PageResult<HcOrder>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "") String status) {
        LambdaQueryWrapper<HcOrder> wrapper = new LambdaQueryWrapper<HcOrder>()
                .eq(StringUtils.hasText(status), HcOrder::getStatus, status)
                .like(StringUtils.hasText(keyword), HcOrder::getOrderNo, keyword)
                .orderByDesc(HcOrder::getCreatedAt);
        Page<HcOrder> result = orderMapper.selectPage(new Page<>(page, pageSize), wrapper);
        return Result.ok(PageResult.of(result));
    }

    @GetMapping("/{id}")
    public Result<Map<String, Object>> get(@PathVariable String id) {
        HcOrder order = orderMapper.selectById(id);
        List<HcOrderItem> items = orderItemMapper.selectList(
                new LambdaQueryWrapper<HcOrderItem>().eq(HcOrderItem::getOrderId, id));
        return Result.ok(Map.of("order", order, "items", items));
    }

    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable String id, @RequestBody Map<String, String> body) {
        HcOrder order = new HcOrder();
        order.setId(id);
        order.setStatus(body.get("status"));
        orderMapper.updateById(order);
        return Result.ok();
    }
}
