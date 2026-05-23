package com.hangcai.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hangcai.common.result.PageResult;
import com.hangcai.common.result.Result;
import com.hangcai.user.entity.HcUser;
import com.hangcai.user.mapper.HcUserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/api/user")
@RequiredArgsConstructor
public class AdminUserController {

    private final HcUserMapper userMapper;

    @GetMapping("/list")
    public Result<PageResult<HcUser>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "") String keyword) {
        LambdaQueryWrapper<HcUser> wrapper = new LambdaQueryWrapper<HcUser>()
                .like(StringUtils.hasText(keyword), HcUser::getName, keyword)
                .or().like(StringUtils.hasText(keyword), HcUser::getPhone, keyword)
                .orderByDesc(HcUser::getCreatedAt);
        Page<HcUser> result = userMapper.selectPage(new Page<>(page, pageSize), wrapper);
        return Result.ok(PageResult.of(result));
    }

    @GetMapping("/{id}")
    public Result<HcUser> get(@PathVariable String id) {
        return Result.ok(userMapper.selectById(id));
    }

    @PutMapping("/{id}")
    public Result<Void> update(@PathVariable String id, @RequestBody HcUser user) {
        user.setId(id);
        userMapper.updateById(user);
        return Result.ok();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable String id) {
        userMapper.deleteById(id);
        return Result.ok();
    }
}
