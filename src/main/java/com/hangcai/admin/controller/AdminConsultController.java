package com.hangcai.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hangcai.common.result.PageResult;
import com.hangcai.common.result.Result;
import com.hangcai.consult.entity.HcConsultBooking;
import com.hangcai.consult.mapper.HcConsultBookingMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/admin/api/consult")
@RequiredArgsConstructor
public class AdminConsultController {

    private final HcConsultBookingMapper bookingMapper;

    @GetMapping("/list")
    public Result<PageResult<HcConsultBooking>> list(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(defaultValue = "") String keyword) {
        LambdaQueryWrapper<HcConsultBooking> wrapper = new LambdaQueryWrapper<HcConsultBooking>()
                .like(StringUtils.hasText(keyword), HcConsultBooking::getName, keyword)
                .orderByDesc(HcConsultBooking::getCreatedAt);
        Page<HcConsultBooking> result = bookingMapper.selectPage(new Page<>(page, pageSize), wrapper);
        return Result.ok(PageResult.of(result));
    }

    @PutMapping("/{id}/status")
    public Result<Void> updateStatus(@PathVariable String id, @RequestBody Map<String, String> body) {
        HcConsultBooking booking = new HcConsultBooking();
        booking.setId(id);
        booking.setStatus(body.get("status"));
        bookingMapper.updateById(booking);
        return Result.ok();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable String id) {
        bookingMapper.deleteById(id);
        return Result.ok();
    }
}
