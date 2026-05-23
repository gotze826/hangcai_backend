package com.hangcai.news.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("hc_news")
public class HcNews {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String categoryId;
    private String categoryName;
    private String title;
    private String summary;
    private String imageUrl;
    private String author;
    private String contentHtml;
    private Integer views;
    private Integer likes;
    private Integer isHot;
    private Integer isFeatured;
    private LocalDateTime publishedAt;
    private String status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
