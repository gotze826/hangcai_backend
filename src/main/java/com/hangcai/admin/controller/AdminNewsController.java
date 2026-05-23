package com.hangcai.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hangcai.common.result.PageResult;
import com.hangcai.common.result.Result;
import com.hangcai.news.entity.HcNews;
import com.hangcai.news.entity.HcNewsCategory;
import com.hangcai.news.mapper.HcNewsCategoryMapper;
import com.hangcai.news.mapper.HcNewsMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/api/news")
@RequiredArgsConstructor
public class AdminNewsController {

    private final HcNewsMapper newsMapper;
    private final HcNewsCategoryMapper categoryMapper;

    @GetMapping("/categories")
    public Result<List<HcNewsCategory>> categories() {
        return Result.ok(categoryMapper.selectList(new LambdaQueryWrapper<HcNewsCategory>().orderByAsc(HcNewsCategory::getSortNo)));
    }

    @PostMapping("/categories")
    public Result<Void> addCategory(@RequestBody HcNewsCategory category) {
        categoryMapper.insert(category);
        return Result.ok();
    }

    @PutMapping("/categories/{id}")
    public Result<Void> updateCategory(@PathVariable String id, @RequestBody HcNewsCategory category) {
        category.setId(id);
        categoryMapper.updateById(category);
        return Result.ok();
    }

    @DeleteMapping("/categories/{id}")
    public Result<Void> deleteCategory(@PathVariable String id) {
        categoryMapper.deleteById(id);
        return Result.ok();
    }

    @GetMapping("/list")
    public Result<PageResult<HcNews>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "") String keyword) {
        LambdaQueryWrapper<HcNews> wrapper = new LambdaQueryWrapper<HcNews>()
                .like(StringUtils.hasText(keyword), HcNews::getTitle, keyword)
                .orderByDesc(HcNews::getCreatedAt);
        Page<HcNews> result = newsMapper.selectPage(new Page<>(page, pageSize), wrapper);
        return Result.ok(PageResult.of(result));
    }

    @GetMapping("/{id}")
    public Result<HcNews> get(@PathVariable String id) {
        return Result.ok(newsMapper.selectById(id));
    }

    @PostMapping
    public Result<Void> add(@RequestBody HcNews news) {
        newsMapper.insert(news);
        return Result.ok();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable String id, @RequestBody HcNews news) {
        news.setId(id);
        newsMapper.updateById(news);
        return Result.ok();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable String id) {
        newsMapper.deleteById(id);
        return Result.ok();
    }
}
