package com.hangcai.cart.dto;

import java.util.List;

public record CheckoutDTO(List<String> itemIds, String addressId) {
}
