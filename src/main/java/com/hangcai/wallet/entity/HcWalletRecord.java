package com.hangcai.wallet.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("hc_wallet_record")
public class HcWalletRecord {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String userId;

    private String title;

    private BigDecimal amount;

    private String recordType;

    private Integer frozen;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;
}
