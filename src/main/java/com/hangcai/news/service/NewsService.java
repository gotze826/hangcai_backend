package com.hangcai.news.service;

import com.hangcai.common.result.PageResult;
import com.hangcai.common.result.Result;
import com.hangcai.news.dto.NewsDetailVO;
import com.hangcai.news.dto.NewsListVO;
import com.hangcai.news.entity.HcNewsCategory;

import java.util.List;
import java.util.Map;

public interface NewsService {

    Result<List<HcNewsCategory>> getCategories();

    Result<NewsListVO> getFeatured();

    Result<PageResult<NewsListVO>> getList(String category, int page, int pageSize, String keyword);

    Result<NewsDetailVO> getDetail(String id);

    Result<Map<String, Object>> getContentDetail(String type, String id);
}
