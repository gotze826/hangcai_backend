package com.hangcai.cart.controller;

import com.hangcai.cart.dto.*;
import com.hangcai.cart.service.CartService;
import com.hangcai.common.result.Result;
import com.hangcai.common.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping("/list")
    public Result<?> list() {
        String userId = SecurityUtil.getCurrentUserId();
        return Result.ok(cartService.getList(userId));
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody AddCartDTO dto) {
        String userId = SecurityUtil.getCurrentUserId();
        cartService.addItem(userId, dto);
        return Result.ok();
    }

    @PutMapping("/update")
    public Result<?> update(@RequestBody UpdateCartDTO dto) {
        cartService.updateItem(dto);
        return Result.ok();
    }

    @DeleteMapping("/remove")
    public Result<?> remove(@RequestBody RemoveCartDTO dto) {
        cartService.removeItems(dto.ids());
        return Result.ok();
    }

    @PostMapping("/checkout")
    public Result<?> checkout(@RequestBody CheckoutDTO dto) {
        String userId = SecurityUtil.getCurrentUserId();
        return Result.ok(cartService.checkout(userId, dto));
    }
}
