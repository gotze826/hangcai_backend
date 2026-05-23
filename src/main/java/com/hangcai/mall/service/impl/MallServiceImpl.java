package com.hangcai.mall.service.impl;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hangcai.common.exception.BizException;
import com.hangcai.common.result.PageResult;
import com.hangcai.common.result.Result;
import com.hangcai.mall.dto.ServiceDetailVO;
import com.hangcai.mall.dto.ServiceListVO;
import com.hangcai.mall.entity.HcMallService;
import com.hangcai.mall.entity.HcServiceCategory;
import com.hangcai.mall.mapper.HcMallServiceMapper;
import com.hangcai.mall.mapper.HcServiceCategoryMapper;
import com.hangcai.mall.service.MallService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MallServiceImpl implements MallService {

    private final HcMallServiceMapper serviceMapper;
    private final HcServiceCategoryMapper categoryMapper;

    @Override
    public Result<List<HcServiceCategory>> getCategories() {
        List<HcServiceCategory> list = categoryMapper.selectList(
                new LambdaQueryWrapper<HcServiceCategory>()
                        .eq(HcServiceCategory::getEnabled, 1)
                        .orderByAsc(HcServiceCategory::getSortNo));
        return Result.ok(list);
    }

    @Override
    public Result<PageResult<ServiceListVO>> getServiceList(String categoryId, int page, int pageSize, String sort, String keyword) {
        LambdaQueryWrapper<HcMallService> wrapper = new LambdaQueryWrapper<HcMallService>()
                .eq(HcMallService::getStatus, "published")
                .eq(StringUtils.hasText(categoryId) && !"all".equals(categoryId), HcMallService::getCategoryId, categoryId)
                .like(StringUtils.hasText(keyword), HcMallService::getName, keyword);

        switch (sort != null ? sort : "hot") {
            case "price_asc" -> wrapper.orderByAsc(HcMallService::getPrice);
            case "price_desc" -> wrapper.orderByDesc(HcMallService::getPrice);
            case "newest" -> wrapper.orderByDesc(HcMallService::getCreatedAt);
            default -> wrapper.orderByDesc(HcMallService::getSales);
        }

        Page<HcMallService> result = serviceMapper.selectPage(new Page<>(page, pageSize), wrapper);
        List<ServiceListVO> voList = result.getRecords().stream().map(this::toListVO).toList();
        return Result.ok(PageResult.of(voList, result.getTotal()));
    }

    @Override
    public Result<ServiceDetailVO> getServiceDetail(String id) {
        HcMallService svc = serviceMapper.selectById(id);
        if (svc == null) {
            throw new BizException(404, "服务不存在");
        }
        return Result.ok(toDetailVO(svc));
    }

    private ServiceListVO toListVO(HcMallService svc) {
        ServiceListVO vo = new ServiceListVO();
        vo.setId(svc.getId());
        vo.setName(svc.getName());
        vo.setDesc(svc.getDescription());
        vo.setImageUrl(svc.getImageUrl());
        vo.setPrice(svc.getPriceText() != null ? svc.getPriceText() : (svc.getPrice() != null ? "¥" + svc.getPrice() : ""));
        vo.setPriceType(svc.getPriceType());
        vo.setTags(parseJsonList(svc.getTagsJson()));
        vo.setBadge(svc.getBadge());
        vo.setBadgeType(svc.getBadgeType());
        return vo;
    }

    private ServiceDetailVO toDetailVO(HcMallService svc) {
        ServiceDetailVO vo = new ServiceDetailVO();
        vo.setId(svc.getId());
        vo.setName(svc.getName());
        vo.setDesc(svc.getDescription());
        vo.setDescription(svc.getDescription());
        vo.setImageUrl(svc.getImageUrl());
        vo.setPrice(svc.getPriceText() != null ? svc.getPriceText() : (svc.getPrice() != null ? "¥" + svc.getPrice() : ""));
        vo.setPriceAmount(svc.getPrice());
        vo.setPriceType(svc.getPriceType());
        vo.setTags(parseJsonList(svc.getTagsJson()));
        vo.setBadge(svc.getBadge());
        vo.setBadgeType(svc.getBadgeType());
        vo.setImages(parseJsonList(svc.getImagesJson()));
        vo.setSpecs(StringUtils.hasText(svc.getSpecsJson()) ? JSONUtil.toList(svc.getSpecsJson(), Map.class) : Collections.emptyList());
        vo.setProvider(Map.of("name", svc.getProviderName() != null ? svc.getProviderName() : "", "cert", svc.getProviderCert() != null ? svc.getProviderCert() : ""));
        vo.setContentHtml(svc.getDescription());
        vo.setSales(svc.getSales());
        return vo;
    }

    @SuppressWarnings("unchecked")
    private List<String> parseJsonList(String json) {
        if (!StringUtils.hasText(json)) {
            return Collections.emptyList();
        }
        return JSONUtil.toList(json, String.class);
    }
}
