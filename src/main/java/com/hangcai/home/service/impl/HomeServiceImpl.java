package com.hangcai.home.service.impl;

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hangcai.common.result.Result;
import com.hangcai.home.entity.HcBanner;
import com.hangcai.home.entity.HcEquipment;
import com.hangcai.home.entity.HcIntroStat;
import com.hangcai.home.entity.HcQualification;
import com.hangcai.home.mapper.HcBannerMapper;
import com.hangcai.home.mapper.HcEquipmentMapper;
import com.hangcai.home.mapper.HcIntroStatMapper;
import com.hangcai.home.mapper.HcQualificationMapper;
import com.hangcai.home.service.HomeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class HomeServiceImpl implements HomeService {

    private final HcBannerMapper bannerMapper;
    private final HcIntroStatMapper introStatMapper;
    private final HcQualificationMapper qualificationMapper;
    private final HcEquipmentMapper equipmentMapper;

    @Override
    public Result<List<Map<String, Object>>> getBanners() {
        List<HcBanner> banners = bannerMapper.selectList(
                new LambdaQueryWrapper<HcBanner>()
                        .eq(HcBanner::getEnabled, 1)
                        .orderByAsc(HcBanner::getSortNo));

        List<Map<String, Object>> list = banners.stream().map(b -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", b.getId());
            m.put("title", b.getTitle());
            m.put("imageUrl", b.getImageUrl());
            m.put("linkType", b.getLinkType());
            m.put("linkUrl", b.getLinkUrl());
            return m;
        }).toList();

        return Result.ok(list);
    }

    @Override
    public Result<Map<String, Object>> getIntro() {
        List<HcIntroStat> stats = introStatMapper.selectList(
                new LambdaQueryWrapper<HcIntroStat>()
                        .eq(HcIntroStat::getEnabled, 1)
                        .orderByAsc(HcIntroStat::getSortNo));

        List<Map<String, String>> statList = stats.stream().map(s -> {
            Map<String, String> m = new LinkedHashMap<>();
            m.put("label", s.getLabel());
            m.put("value", s.getValue());
            return m;
        }).toList();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("title", "航材热工技术有限公司");
        result.put("content", "专注于航空材料热处理工艺研发与服务，为航空航天领域提供专业的材料热处理解决方案。");
        result.put("stats", statList);

        return Result.ok(result);
    }

    @Override
    public Result<List<Map<String, Object>>> getQualifications() {
        List<HcQualification> list = qualificationMapper.selectList(
                new LambdaQueryWrapper<HcQualification>()
                        .eq(HcQualification::getEnabled, 1)
                        .orderByAsc(HcQualification::getSortNo));

        List<Map<String, Object>> result = list.stream().map(q -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", q.getId());
            m.put("name", q.getName());
            m.put("icon", q.getIcon());
            return m;
        }).toList();

        return Result.ok(result);
    }

    @Override
    public Result<Map<String, Object>> getTechData() {
        Map<String, Object> data = new LinkedHashMap<>();

        Map<String, String> patents = new LinkedHashMap<>();
        patents.put("count", "1,280+");
        patents.put("growth", "12%");
        data.put("patents", patents);

        data.put("papers", 456);

        Map<String, Object> projects = new LinkedHashMap<>();
        projects.put("count", 34);
        projects.put("desc", "项正在进行");
        data.put("projects", projects);

        return Result.ok(data);
    }

    @Override
    public Result<Map<String, Object>> getEquipment(int page, int pageSize) {
        Page<HcEquipment> pageParam = new Page<>(page, pageSize);
        Page<HcEquipment> pageResult = equipmentMapper.selectPage(pageParam,
                new LambdaQueryWrapper<HcEquipment>()
                        .eq(HcEquipment::getEnabled, 1)
                        .orderByAsc(HcEquipment::getSortNo));

        List<Map<String, Object>> items = pageResult.getRecords().stream().map(e -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("id", e.getId());
            m.put("name", e.getName());
            m.put("imageUrl", e.getImageUrl());
            m.put("status", e.getStatus());
            m.put("loadRate", e.getLoadRate());
            m.put("specs", e.getSpecsJson() != null ? JSONUtil.parseArray(e.getSpecsJson()) : List.of());
            return m;
        }).toList();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("total", pageResult.getTotal());
        result.put("items", items);

        return Result.ok(result);
    }
}
