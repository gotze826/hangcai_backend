package com.hangcai.contract.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("hc_contract")
public class HcContract {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String userId;
    private String title;
    private String summary;
    private String url;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
