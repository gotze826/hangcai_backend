package com.hangcai.news.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hangcai.common.exception.BizException;
import com.hangcai.common.result.PageResult;
import com.hangcai.common.result.Result;
import com.hangcai.news.dto.NewsDetailVO;
import com.hangcai.news.dto.NewsListVO;
import com.hangcai.news.entity.HcNews;
import com.hangcai.news.entity.HcNewsCategory;
import com.hangcai.news.mapper.HcNewsCategoryMapper;
import com.hangcai.news.mapper.HcNewsMapper;
import com.hangcai.news.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final HcNewsMapper newsMapper;
    private final HcNewsCategoryMapper categoryMapper;
    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy.MM.dd");

    @Override
    public Result<List<HcNewsCategory>> getCategories() {
        List<HcNewsCategory> list = categoryMapper.selectList(
                new LambdaQueryWrapper<HcNewsCategory>()
                        .eq(HcNewsCategory::getEnabled, 1)
                        .orderByAsc(HcNewsCategory::getSortNo));
        return Result.ok(list);
    }

    @Override
    public Result<NewsListVO> getFeatured() {
        HcNews news = newsMapper.selectOne(
                new LambdaQueryWrapper<HcNews>()
                        .eq(HcNews::getIsFeatured, 1)
                        .eq(HcNews::getStatus, "published")
                        .last("LIMIT 1"));
        if (news == null) {
            news = newsMapper.selectOne(
                    new LambdaQueryWrapper<HcNews>()
                            .eq(HcNews::getStatus, "published")
                            .orderByDesc(HcNews::getPublishedAt)
                            .last("LIMIT 1"));
        }
        return Result.ok(news == null ? null : toListVO(news));
    }

    @Override
    public Result<PageResult<NewsListVO>> getList(String category, int page, int pageSize, String keyword) {
        LambdaQueryWrapper<HcNews> wrapper = new LambdaQueryWrapper<HcNews>()
                .eq(HcNews::getStatus, "published")
                .like(StringUtils.hasText(keyword), HcNews::getTitle, keyword)
                .eq(StringUtils.hasText(category) && !"all".equals(category), HcNews::getCategoryId, category)
                .orderByDesc(HcNews::getPublishedAt);

        Page<HcNews> result = newsMapper.selectPage(new Page<>(page, pageSize), wrapper);
        List<NewsListVO> voList = result.getRecords().stream().map(this::toListVO).toList();
        return Result.ok(PageResult.of(voList, result.getTotal()));
    }

    @Override
    public Result<NewsDetailVO> getDetail(String id) {
        HcNews news = newsMapper.selectById(id);
        if (news == null) {
            throw new BizException(404, "新闻不存在");
        }
        news.setViews((news.getViews() == null ? 0 : news.getViews()) + 1);
        newsMapper.updateById(news);

        NewsDetailVO vo = new NewsDetailVO();
        vo.setId(news.getId());
        vo.setTitle(news.getTitle());
        vo.setSummary(news.getSummary());
        vo.setImageUrl(news.getImageUrl());
        vo.setCategory(news.getCategoryName());
        vo.setCategoryType(news.getCategoryId());
        vo.setDate(news.getPublishedAt() != null ? news.getPublishedAt().format(DATE_FMT) : "");
        vo.setViews(news.getViews());
        vo.setLikes(news.getLikes());
        vo.setIsHot(news.getIsHot());
        vo.setAuthor(news.getAuthor());
        vo.setContentHtml(news.getContentHtml());
        vo.setContent(news.getContentHtml());
        return Result.ok(vo);
    }

    @Override
    public Result<Map<String, Object>> getContentDetail(String type, String id) {
        Map<String, Object> result = new LinkedHashMap<>();
        if ("news".equals(type)) {
            NewsDetailVO vo = getDetail(id).getData();
            result.put("id", vo.getId());
            result.put("title", vo.getTitle());
            result.put("contentHtml", vo.getContentHtml());
        } else {
            result.put("id", id);
            result.put("type", type);
        }
        return Result.ok(result);
    }

    private NewsListVO toListVO(HcNews news) {
        NewsListVO vo = new NewsListVO();
        vo.setId(news.getId());
        vo.setTitle(news.getTitle());
        vo.setSummary(news.getSummary());
        vo.setImageUrl(news.getImageUrl());
        vo.setCategory(news.getCategoryName());
        vo.setCategoryType(news.getCategoryId());
        vo.setDate(news.getPublishedAt() != null ? news.getPublishedAt().format(DATE_FMT) : "");
        vo.setViews(news.getViews());
        vo.setLikes(news.getLikes());
        vo.setIsHot(news.getIsHot());
        return vo;
    }
}
