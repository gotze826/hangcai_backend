package com.hangcai.home.service;

import com.hangcai.common.result.Result;

import java.util.List;
import java.util.Map;

public interface HomeService {

    Result<List<Map<String, Object>>> getBanners();

    Result<Map<String, Object>> getIntro();

    Result<List<Map<String, Object>>> getQualifications();

    Result<Map<String, Object>> getTechData();

    Result<Map<String, Object>> getEquipment(int page, int pageSize);
}
