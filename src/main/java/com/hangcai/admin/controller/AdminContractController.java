package com.hangcai.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hangcai.common.result.PageResult;
import com.hangcai.common.result.Result;
import com.hangcai.contract.entity.HcContract;
import com.hangcai.contract.mapper.HcContractMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/api/contract")
@RequiredArgsConstructor
public class AdminContractController {

    private final HcContractMapper contractMapper;

    @GetMapping("/list")
    public Result<PageResult<HcContract>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "") String keyword) {
        LambdaQueryWrapper<HcContract> wrapper = new LambdaQueryWrapper<HcContract>()
                .like(StringUtils.hasText(keyword), HcContract::getTitle, keyword)
                .orderByDesc(HcContract::getCreatedAt);
        Page<HcContract> result = contractMapper.selectPage(new Page<>(page, pageSize), wrapper);
        return Result.ok(PageResult.of(result));
    }

    @PostMapping
    public Result<Void> add(@RequestBody HcContract contract) {
        contractMapper.insert(contract);
        return Result.ok();
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable String id, @RequestBody HcContract contract) {
        contract.setId(id);
        contractMapper.updateById(contract);
        return Result.ok();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable String id) {
        contractMapper.deleteById(id);
        return Result.ok();
    }
}
