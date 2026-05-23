package com.hangcai.order.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("hc_order_item")
public class HcOrderItem {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String orderId;

    private String serviceId;

    private String serviceName;

    private String spec;

    private String imageUrl;

    private BigDecimal price;

    private Integer quantity;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}
