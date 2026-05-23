package com.hangcai.home.controller;

import com.hangcai.common.result.Result;
import com.hangcai.home.service.HomeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/home")
@RequiredArgsConstructor
public class HomeController {

    private final HomeService homeService;

    @GetMapping("/banners")
    public Result<List<Map<String, Object>>> getBanners() {
        return homeService.getBanners();
    }

    @GetMapping("/intro")
    public Result<Map<String, Object>> getIntro() {
        return homeService.getIntro();
    }

    @GetMapping("/qualifications")
    public Result<List<Map<String, Object>>> getQualifications() {
        return homeService.getQualifications();
    }

    @GetMapping("/tech-data")
    public Result<Map<String, Object>> getTechData() {
        return homeService.getTechData();
    }

    @GetMapping("/equipment")
    public Result<Map<String, Object>> getEquipment(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize) {
        return homeService.getEquipment(page, pageSize);
    }
}
