package com.hangcai.invoice.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("hc_invoice")
public class HcInvoice {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String userId;
    private String orderId;
    private String type;
    private String title;
    private String taxNo;
    private String phone;
    private String bank;
    private String bankAccount;
    private String status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
