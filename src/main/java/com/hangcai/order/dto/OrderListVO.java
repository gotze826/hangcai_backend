package com.hangcai.order.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderListVO {

    private String id;
    private String orderNo;
    private String status;
    private String statusText;
    private List<OrderItemVO> items;
    private BigDecimal totalAmount;
    private LocalDateTime createTime;

    @Data
    public static class OrderItemVO {
        private String id;
        private String serviceId;
        private String serviceName;
        private String spec;
        private String imageUrl;
        private BigDecimal price;
        private Integer quantity;
    }
}
