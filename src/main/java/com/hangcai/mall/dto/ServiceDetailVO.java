package com.hangcai.mall.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@EqualsAndHashCode(callSuper = true)
public class ServiceDetailVO extends ServiceListVO {
    private String description;
    private List<String> images;
    private BigDecimal priceAmount;
    private List<Map<String, String>> specs;
    private Map<String, String> provider;
    private String contentHtml;
    private Integer sales;
}
