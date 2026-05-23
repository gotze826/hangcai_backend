package com.hangcai.order.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("hc_order")
public class HcOrder {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String orderNo;

    private String userId;

    private String status;

    private BigDecimal totalAmount;

    private BigDecimal freight;

    private String addressSnapshot;

    private LocalDateTime payTime;

    private LocalDateTime completeTime;

    private String refundReason;

    private BigDecimal refundAmount;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
