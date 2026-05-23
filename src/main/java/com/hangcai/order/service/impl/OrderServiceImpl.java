package com.hangcai.order.service.impl;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hangcai.common.exception.BizException;
import com.hangcai.common.result.PageResult;
import com.hangcai.order.dto.OrderDetailVO;
import com.hangcai.order.dto.OrderListVO;
import com.hangcai.order.entity.HcOrder;
import com.hangcai.order.entity.HcOrderItem;
import com.hangcai.order.mapper.HcOrderItemMapper;
import com.hangcai.order.mapper.HcOrderMapper;
import com.hangcai.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final HcOrderMapper orderMapper;
    private final HcOrderItemMapper orderItemMapper;

    private static final Map<String, String> STATUS_TEXT_MAP = Map.of(
            "pending", "待付款",
            "processing", "服务中",
            "completed", "已完成",
            "refund", "退款中"
    );

    @Override
    public PageResult<OrderListVO> getList(String userId, String status, int page, int pageSize) {
        LambdaQueryWrapper<HcOrder> wrapper = new LambdaQueryWrapper<HcOrder>()
                .eq(HcOrder::getUserId, userId)
                .eq(status != null && !status.isEmpty(), HcOrder::getStatus, status)
                .orderByDesc(HcOrder::getCreatedAt);

        Page<HcOrder> pageResult = orderMapper.selectPage(new Page<>(page, pageSize), wrapper);

        Page<OrderListVO> voPage = new Page<>(pageResult.getCurrent(), pageResult.getSize(), pageResult.getTotal());
        voPage.setRecords(pageResult.getRecords().stream().map(this::toListVO).collect(Collectors.toList()));

        return PageResult.of(voPage);
    }

    @Override
    public OrderDetailVO getDetail(String orderId) {
        HcOrder order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new BizException(404, "订单不存在");
        }

        OrderDetailVO vo = new OrderDetailVO();
        vo.setId(order.getId());
        vo.setOrderNo(order.getOrderNo());
        vo.setStatus(order.getStatus());
        vo.setStatusText(STATUS_TEXT_MAP.getOrDefault(order.getStatus(), order.getStatus()));
        vo.setTotalAmount(order.getTotalAmount());
        vo.setCreateTime(order.getCreatedAt());
        vo.setItems(getOrderItems(order.getId()));
        vo.setFreight(order.getFreight());
        vo.setPayTime(order.getPayTime());
        vo.setCompleteTime(order.getCompleteTime());
        vo.setRefundReason(order.getRefundReason());
        vo.setRefundAmount(order.getRefundAmount());

        if (order.getAddressSnapshot() != null && !order.getAddressSnapshot().isEmpty()) {
            vo.setAddress(JSONUtil.parseObj(order.getAddressSnapshot()));
        }

        return vo;
    }

    private OrderListVO toListVO(HcOrder order) {
        OrderListVO vo = new OrderListVO();
        vo.setId(order.getId());
        vo.setOrderNo(order.getOrderNo());
        vo.setStatus(order.getStatus());
        vo.setStatusText(STATUS_TEXT_MAP.getOrDefault(order.getStatus(), order.getStatus()));
        vo.setTotalAmount(order.getTotalAmount());
        vo.setCreateTime(order.getCreatedAt());
        vo.setItems(getOrderItems(order.getId()));
        return vo;
    }

    private List<OrderListVO.OrderItemVO> getOrderItems(String orderId) {
        List<HcOrderItem> items = orderItemMapper.selectList(
                new LambdaQueryWrapper<HcOrderItem>().eq(HcOrderItem::getOrderId, orderId));
        return items.stream().map(item -> {
            OrderListVO.OrderItemVO vo = new OrderListVO.OrderItemVO();
            vo.setId(item.getId());
            vo.setServiceId(item.getServiceId());
            vo.setServiceName(item.getServiceName());
            vo.setSpec(item.getSpec());
            vo.setImageUrl(item.getImageUrl());
            vo.setPrice(item.getPrice());
            vo.setQuantity(item.getQuantity());
            return vo;
        }).collect(Collectors.toList());
    }
}
