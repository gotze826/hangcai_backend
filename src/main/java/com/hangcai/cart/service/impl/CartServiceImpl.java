package com.hangcai.cart.service.impl;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hangcai.address.entity.HcAddress;
import com.hangcai.address.mapper.HcAddressMapper;
import com.hangcai.cart.dto.*;
import com.hangcai.cart.entity.HcCartItem;
import com.hangcai.cart.mapper.HcCartItemMapper;
import com.hangcai.cart.service.CartService;
import com.hangcai.common.exception.BizException;
import com.hangcai.mall.mapper.HcMallServiceMapper;
import com.hangcai.order.entity.HcOrder;
import com.hangcai.order.entity.HcOrderItem;
import com.hangcai.order.mapper.HcOrderItemMapper;
import com.hangcai.order.mapper.HcOrderMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final HcCartItemMapper cartItemMapper;
    private final HcMallServiceMapper serviceMapper;
    private final HcOrderMapper orderMapper;
    private final HcOrderItemMapper orderItemMapper;
    private final HcAddressMapper addressMapper;

    @Override
    public Map<String, Object> getList(String userId) {
        List<HcCartItem> cartItems = cartItemMapper.selectList(
                new LambdaQueryWrapper<HcCartItem>()
                        .eq(HcCartItem::getUserId, userId)
                        .orderByDesc(HcCartItem::getCreatedAt));

        List<CartItemVO> voList = cartItems.stream().map(item -> {
            CartItemVO vo = new CartItemVO();
            vo.setId(item.getId());
            vo.setServiceId(item.getServiceId());
            vo.setSpec(item.getSpec());
            vo.setQuantity(item.getQuantity());
            vo.setChecked(item.getChecked());

            var svc = serviceMapper.selectById(item.getServiceId());
            if (svc != null) {
                vo.setName(svc.getName());
                vo.setImageUrl(svc.getImageUrl());
                vo.setPrice(svc.getPrice());
            }
            return vo;
        }).collect(Collectors.toList());

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("items", voList);
        result.put("totalCount", voList.size());
        return result;
    }

    @Override
    public void addItem(String userId, AddCartDTO dto) {
        HcCartItem item = new HcCartItem();
        item.setUserId(userId);
        item.setServiceId(dto.serviceId());
        item.setSpec(dto.spec());
        item.setQuantity(dto.quantity());
        item.setChecked(1);
        cartItemMapper.insert(item);
    }

    @Override
    public void updateItem(UpdateCartDTO dto) {
        HcCartItem item = cartItemMapper.selectById(dto.id());
        if (item == null) {
            throw new BizException(404, "购物车项不存在");
        }
        if (dto.quantity() != null) {
            item.setQuantity(dto.quantity());
        }
        if (dto.checked() != null) {
            item.setChecked(dto.checked() ? 1 : 0);
        }
        cartItemMapper.updateById(item);
    }

    @Override
    public void removeItems(List<String> ids) {
        cartItemMapper.deleteBatchIds(ids);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> checkout(String userId, CheckoutDTO dto) {
        List<HcCartItem> cartItems = cartItemMapper.selectBatchIds(dto.itemIds());
        if (cartItems.isEmpty()) {
            throw new BizException(400, "未选择商品");
        }

        String addressSnapshot = null;
        if (dto.addressId() != null) {
            HcAddress address = addressMapper.selectById(dto.addressId());
            if (address != null) {
                addressSnapshot = JSONUtil.toJsonStr(address);
            }
        }

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<HcOrderItem> orderItems = new ArrayList<>();
        for (HcCartItem cartItem : cartItems) {
            var svc = serviceMapper.selectById(cartItem.getServiceId());
            BigDecimal price = svc != null && svc.getPrice() != null ? svc.getPrice() : BigDecimal.ZERO;
            BigDecimal lineTotal = price.multiply(BigDecimal.valueOf(cartItem.getQuantity()));
            totalAmount = totalAmount.add(lineTotal);

            HcOrderItem oi = new HcOrderItem();
            oi.setOrderId(null);
            oi.setServiceId(cartItem.getServiceId());
            oi.setServiceName(svc != null ? svc.getName() : "");
            oi.setSpec(cartItem.getSpec());
            oi.setImageUrl(svc != null ? svc.getImageUrl() : null);
            oi.setPrice(price);
            oi.setQuantity(cartItem.getQuantity());
            orderItems.add(oi);
        }

        String orderNo = "HC" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));

        HcOrder order = new HcOrder();
        order.setOrderNo(orderNo);
        order.setUserId(userId);
        order.setStatus("pending");
        order.setTotalAmount(totalAmount);
        order.setFreight(BigDecimal.ZERO);
        order.setAddressSnapshot(addressSnapshot);
        orderMapper.insert(order);

        for (HcOrderItem oi : orderItems) {
            oi.setOrderId(order.getId());
            orderItemMapper.insert(oi);
        }

        cartItemMapper.deleteBatchIds(dto.itemIds());

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("orderId", order.getId());
        result.put("totalAmount", totalAmount);
        return result;
    }
}
