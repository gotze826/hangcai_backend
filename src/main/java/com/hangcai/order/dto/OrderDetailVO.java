package com.hangcai.order.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
public class OrderDetailVO extends OrderListVO {

    private Object address;
    private BigDecimal freight;
    private LocalDateTime payTime;
    private LocalDateTime completeTime;
    private String trackingInfo;
    private String refundReason;
    private BigDecimal refundAmount;
}
