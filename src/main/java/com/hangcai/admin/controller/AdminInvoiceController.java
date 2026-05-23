package com.hangcai.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hangcai.common.result.PageResult;
import com.hangcai.common.result.Result;
import com.hangcai.invoice.entity.HcInvoice;
import com.hangcai.invoice.mapper.HcInvoiceMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/admin/api/invoice")
@RequiredArgsConstructor
public class AdminInvoiceController {

    private final HcInvoiceMapper invoiceMapper;

    @GetMapping("/list")
    public Result<PageResult<HcInvoice>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "") String keyword) {
        LambdaQueryWrapper<HcInvoice> wrapper = new LambdaQueryWrapper<HcInvoice>()
                .like(StringUtils.hasText(keyword), HcInvoice::getTitle, keyword)
                .orderByDesc(HcInvoice::getCreatedAt);
        Page<HcInvoice> result = invoiceMapper.selectPage(new Page<>(page, pageSize), wrapper);
        return Result.ok(PageResult.of(result));
    }

    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable String id, @RequestBody Map<String, String> body) {
        HcInvoice invoice = new HcInvoice();
        invoice.setId(id);
        invoice.setStatus(body.get("status"));
        invoiceMapper.updateById(invoice);
        return Result.ok();
    }
}
