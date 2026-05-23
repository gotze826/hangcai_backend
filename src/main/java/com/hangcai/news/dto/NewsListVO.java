package com.hangcai.news.dto;

import lombok.Data;

@Data
public class NewsListVO {
    private String id;
    private String title;
    private String summary;
    private String imageUrl;
    private String category;
    private String categoryType;
    private String date;
    private Integer views;
    private Integer likes;
    private Integer isHot;
}
