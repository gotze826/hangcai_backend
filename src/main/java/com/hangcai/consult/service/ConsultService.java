package com.hangcai.consult.service;

import com.hangcai.common.result.Result;
import com.hangcai.consult.dto.ConsultBookDTO;

import java.util.Map;

public interface ConsultService {
    Result<Map<String, String>> book(String userId, ConsultBookDTO dto);
}
