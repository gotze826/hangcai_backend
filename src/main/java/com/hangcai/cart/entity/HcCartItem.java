package com.hangcai.cart.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("hc_cart_item")
public class HcCartItem {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String userId;

    private String serviceId;

    private String spec;

    private Integer quantity;

    private Integer checked;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
