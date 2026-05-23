package com.hangcai.cart.service;

import com.hangcai.cart.dto.*;

import java.util.Map;

public interface CartService {

    Map<String, Object> getList(String userId);

    void addItem(String userId, AddCartDTO dto);

    void updateItem(UpdateCartDTO dto);

    void removeItems(java.util.List<String> ids);

    Map<String, Object> checkout(String userId, CheckoutDTO dto);
}
