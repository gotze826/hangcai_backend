package com.hangcai.contract.controller;

import com.hangcai.common.result.Result;
import com.hangcai.contract.entity.HcContract;
import com.hangcai.contract.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contracts")
@RequiredArgsConstructor
public class ContractController {

    private final ContractService contractService;

    @GetMapping("/list")
    public Result<List<HcContract>> list() {
        return contractService.getList();
    }
}
