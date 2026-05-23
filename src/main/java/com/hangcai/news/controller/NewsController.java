package com.hangcai.news.controller;

import com.hangcai.common.result.PageResult;
import com.hangcai.common.result.Result;
import com.hangcai.news.dto.NewsDetailVO;
import com.hangcai.news.dto.NewsListVO;
import com.hangcai.news.entity.HcNewsCategory;
import com.hangcai.news.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    @GetMapping("/categories")
    public Result<List<HcNewsCategory>> categories() {
        return newsService.getCategories();
    }

    @GetMapping("/featured")
    public Result<NewsListVO> featured() {
        return newsService.getFeatured();
    }

    @GetMapping("/list")
    public Result<PageResult<NewsListVO>> list(
            @RequestParam(defaultValue = "all") String category,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "") String keyword) {
        return newsService.getList(category, page, pageSize, keyword);
    }

    @GetMapping("/detail/{id}")
    public Result<NewsDetailVO> detail(@PathVariable String id) {
        return newsService.getDetail(id);
    }
}
