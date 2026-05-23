package com.hangcai.contract.service.impl;

import com.hangcai.common.result.Result;
import com.hangcai.contract.entity.HcContract;
import com.hangcai.contract.mapper.HcContractMapper;
import com.hangcai.contract.service.ContractService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContractServiceImpl implements ContractService {

    private final HcContractMapper contractMapper;

    @Override
    public Result<List<HcContract>> getList() {
        return Result.ok(contractMapper.selectList(null));
    }
}
