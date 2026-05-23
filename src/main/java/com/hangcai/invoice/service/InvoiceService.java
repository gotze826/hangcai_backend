package com.hangcai.invoice.service;

import com.hangcai.common.result.Result;
import com.hangcai.invoice.dto.InvoiceApplyDTO;

import java.util.Map;

public interface InvoiceService {
    Result<Map<String, Object>> apply(String userId, InvoiceApplyDTO dto);
}
