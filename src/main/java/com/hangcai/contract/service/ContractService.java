package com.hangcai.contract.service;

import com.hangcai.common.result.Result;
import com.hangcai.contract.entity.HcContract;

import java.util.List;

public interface ContractService {
    Result<List<HcContract>> getList();
}
