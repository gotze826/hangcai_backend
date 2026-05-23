package com.hangcai.cart.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartItemVO {

    private String id;
    private String serviceId;
    private String name;
    private String spec;
    private String imageUrl;
    private BigDecimal price;
    private Integer quantity;
    private Integer checked;
}
