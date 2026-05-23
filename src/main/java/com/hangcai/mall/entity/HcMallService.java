package com.hangcai.mall.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("hc_service")
public class HcMallService {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String categoryId;
    private String name;
    private String description;
    private String imageUrl;
    private String imagesJson;
    private BigDecimal price;
    private String priceText;
    private String priceType;
    private String badge;
    private String badgeType;
    private String tagsJson;
    private String specsJson;
    private String providerName;
    private String providerCert;
    private Integer sales;
    private String status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
