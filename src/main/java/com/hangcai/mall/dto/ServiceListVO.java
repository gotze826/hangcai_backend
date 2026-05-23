package com.hangcai.mall.dto;

import lombok.Data;

import java.util.List;

@Data
public class ServiceListVO {
    private String id;
    private String name;
    private String desc;
    private String imageUrl;
    private String price;
    private String priceType;
    private List<String> tags;
    private String badge;
    private String badgeType;
}
