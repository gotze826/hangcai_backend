package com.hangcai.wallet.controller;

import com.hangcai.common.result.Result;
import com.hangcai.common.util.SecurityUtil;
import com.hangcai.wallet.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wallet")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @GetMapping("/overview")
    public Result<?> overview() {
        String userId = SecurityUtil.getCurrentUserId();
        return Result.ok(walletService.getOverview(userId));
    }
}
