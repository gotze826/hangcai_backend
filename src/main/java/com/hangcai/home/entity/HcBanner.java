package com.hangcai.home.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("hc_banner")
public class HcBanner {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String title;
    private String imageUrl;
    private String linkType;
    private String linkUrl;
    private Integer sortNo;
    private Integer enabled;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
