package com.hangcai.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hangcai.common.result.PageResult;
import com.hangcai.common.result.Result;
import com.hangcai.mall.entity.HcMallService;
import com.hangcai.mall.entity.HcServiceCategory;
import com.hangcai.mall.mapper.HcMallServiceMapper;
import com.hangcai.mall.mapper.HcServiceCategoryMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/api/mall")
@RequiredArgsConstructor
public class AdminMallController {

    private final HcMallServiceMapper serviceMapper;
    private final HcServiceCategoryMapper categoryMapper;

    @GetMapping("/categories")
    public Result<List<HcServiceCategory>> categories() {
        return Result.ok(categoryMapper.selectList(new LambdaQueryWrapper<HcServiceCategory>().orderByAsc(HcServiceCategory::getSortNo)));
    }

    @PostMapping("/categories")
    public Result<Void> addCategory(@RequestBody HcServiceCategory category) {
        categoryMapper.insert(category);
        return Result.ok();
    }

    @PutMapping("/categories/{id}")
    public Result<Void> updateCategory(@PathVariable String id, @RequestBody HcServiceCategory category) {
        category.setId(id);
        categoryMapper.updateById(category);
        return Result.ok();
    }

    @DeleteMapping("/categories/{id}")
    public Result<Void> deleteCategory(@PathVariable String id) {
        categoryMapper.deleteById(id);
        return Result.ok();
    }

    @GetMapping("/services")
    public Result<PageResult<HcMallService>> services(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "") String keyword) {
        LambdaQueryWrapper<HcMallService> wrapper = new LambdaQueryWrapper<HcMallService>()
                .like(StringUtils.hasText(keyword), HcMallService::getName, keyword)
                .orderByDesc(HcMallService::getCreatedAt);
        Page<HcMallService> result = serviceMapper.selectPage(new Page<>(page, pageSize), wrapper);
        return Result.ok(PageResult.of(result));
    }

    @GetMapping("/services/{id}")
    public Result<HcMallService> getService(@PathVariable String id) {
        return Result.ok(serviceMapper.selectById(id));
    }

    @PostMapping("/services")
    public Result<Void> addService(@RequestBody HcMallService service) {
        serviceMapper.insert(service);
        return Result.ok();
    }

    @PutMapping("/services/{id}")
    public Result<Void> updateService(@PathVariable String id, @RequestBody HcMallService service) {
        service.setId(id);
        serviceMapper.updateById(service);
        return Result.ok();
    }

    @DeleteMapping("/services/{id}")
    public Result<Void> deleteService(@PathVariable String id) {
        serviceMapper.deleteById(id);
        return Result.ok();
    }
}
