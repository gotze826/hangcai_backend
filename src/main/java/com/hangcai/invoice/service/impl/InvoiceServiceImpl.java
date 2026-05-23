package com.hangcai.invoice.service.impl;

import com.hangcai.common.result.Result;
import com.hangcai.invoice.dto.InvoiceApplyDTO;
import com.hangcai.invoice.entity.HcInvoice;
import com.hangcai.invoice.mapper.HcInvoiceMapper;
import com.hangcai.invoice.service.InvoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class InvoiceServiceImpl implements InvoiceService {

    private final HcInvoiceMapper invoiceMapper;

    @Override
    public Result<Map<String, Object>> apply(String userId, InvoiceApplyDTO dto) {
        HcInvoice invoice = new HcInvoice();
        invoice.setUserId(userId);
        invoice.setOrderId(dto.orderId());
        invoice.setType(dto.type());
        invoice.setTitle(dto.title());
        invoice.setTaxNo(dto.taxNo());
        invoice.setPhone(dto.phone());
        invoice.setBank(dto.bank());
        invoice.setBankAccount(dto.bankAccount());
        invoice.setStatus("审核中");
        invoiceMapper.insert(invoice);
        return Result.ok(Map.of("invoiceId", invoice.getId(), "status", "审核中"));
    }
}
