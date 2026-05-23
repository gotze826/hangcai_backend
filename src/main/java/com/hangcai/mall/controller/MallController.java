package com.hangcai.mall.controller;

import com.hangcai.common.result.PageResult;
import com.hangcai.common.result.Result;
import com.hangcai.mall.dto.ServiceDetailVO;
import com.hangcai.mall.dto.ServiceListVO;
import com.hangcai.mall.entity.HcServiceCategory;
import com.hangcai.mall.service.MallService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mall")
@RequiredArgsConstructor
public class MallController {

    private final MallService mallService;

    @GetMapping("/categories")
    public Result<List<HcServiceCategory>> categories() {
        return mallService.getCategories();
    }

    @GetMapping("/services")
    public Result<PageResult<ServiceListVO>> services(
            @RequestParam(defaultValue = "all") String categoryId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "hot") String sort,
            @RequestParam(defaultValue = "") String keyword) {
        return mallService.getServiceList(categoryId, page, pageSize, sort, keyword);
    }

    @GetMapping("/service/{id}")
    public Result<ServiceDetailVO> serviceDetail(@PathVariable String id) {
        return mallService.getServiceDetail(id);
    }
}
