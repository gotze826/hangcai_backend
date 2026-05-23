package com.hangcai.order.service;

import com.hangcai.common.result.PageResult;
import com.hangcai.order.dto.OrderDetailVO;
import com.hangcai.order.dto.OrderListVO;

public interface OrderService {

    PageResult<OrderListVO> getList(String userId, String status, int page, int pageSize);

    OrderDetailVO getDetail(String orderId);
}
