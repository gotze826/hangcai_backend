package com.hangcai.address.controller;

import com.hangcai.address.dto.AddressDTO;
import com.hangcai.address.service.AddressService;
import com.hangcai.common.result.Result;
import com.hangcai.common.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @GetMapping("/list")
    public Result<?> list() {
        String userId = SecurityUtil.getCurrentUserId();
        return Result.ok(addressService.getList(userId));
    }

    @PostMapping("/add")
    public Result<?> add(@RequestBody AddressDTO dto) {
        String userId = SecurityUtil.getCurrentUserId();
        addressService.add(userId, dto);
        return Result.ok();
    }
}
