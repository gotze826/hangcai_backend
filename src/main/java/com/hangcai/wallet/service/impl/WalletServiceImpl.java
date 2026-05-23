package com.hangcai.wallet.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.hangcai.wallet.entity.HcWalletRecord;
import com.hangcai.wallet.mapper.HcWalletRecordMapper;
import com.hangcai.wallet.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class WalletServiceImpl implements WalletService {

    private final HcWalletRecordMapper walletRecordMapper;

    @Override
    public Map<String, Object> getOverview(String userId) {
        List<HcWalletRecord> records = walletRecordMapper.selectList(
                new LambdaQueryWrapper<HcWalletRecord>()
                        .eq(HcWalletRecord::getUserId, userId)
                        .orderByDesc(HcWalletRecord::getCreatedAt));

        BigDecimal income = BigDecimal.ZERO;
        BigDecimal expense = BigDecimal.ZERO;
        for (HcWalletRecord r : records) {
            if ("in".equals(r.getRecordType())) {
                income = income.add(r.getAmount());
            } else if ("out".equals(r.getRecordType())) {
                expense = expense.add(r.getAmount());
            }
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("balance", income.subtract(expense));
        result.put("frozen", "0.00");
        result.put("records", records);
        return result;
    }
}
