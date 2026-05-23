package com.hangcai.mall.service;

import com.hangcai.common.result.PageResult;
import com.hangcai.common.result.Result;
import com.hangcai.mall.dto.ServiceDetailVO;
import com.hangcai.mall.dto.ServiceListVO;
import com.hangcai.mall.entity.HcServiceCategory;

import java.util.List;

public interface MallService {

    Result<List<HcServiceCategory>> getCategories();

    Result<PageResult<ServiceListVO>> getServiceList(String categoryId, int page, int pageSize, String sort, String keyword);

    Result<ServiceDetailVO> getServiceDetail(String id);
}
