package com.hangcai.invoice.controller;

import com.hangcai.common.result.Result;
import com.hangcai.common.util.SecurityUtil;
import com.hangcai.invoice.dto.InvoiceApplyDTO;
import com.hangcai.invoice.service.InvoiceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/invoice")
@RequiredArgsConstructor
public class InvoiceController {

    private final InvoiceService invoiceService;

    @PostMapping("/apply")
    public Result<Map<String, Object>> apply(@Valid @RequestBody InvoiceApplyDTO dto) {
        return invoiceService.apply(SecurityUtil.getCurrentUserId(), dto);
    }
}
