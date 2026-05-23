package com.hangcai.home.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("hc_equipment")
public class HcEquipment {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String name;
    private String imageUrl;
    private String status;
    private String loadRate;
    private String specsJson;
    private Integer sortNo;
    private Integer enabled;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
