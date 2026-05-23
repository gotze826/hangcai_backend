package com.hangcai.news.controller;

import com.hangcai.common.result.Result;
import com.hangcai.news.service.NewsService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/content")
@RequiredArgsConstructor
public class ContentController {

    private final NewsService newsService;

    @GetMapping("/detail")
    public Result<Map<String, Object>> detail(@RequestParam String type, @RequestParam String id) {
        return newsService.getContentDetail(type, id);
    }
}
