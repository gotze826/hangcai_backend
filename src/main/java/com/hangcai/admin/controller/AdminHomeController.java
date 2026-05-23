package com.hangcai.admin.controller;

import com.hangcai.common.result.Result;
import com.hangcai.home.entity.HcBanner;
import com.hangcai.home.entity.HcEquipment;
import com.hangcai.home.entity.HcIntroStat;
import com.hangcai.home.entity.HcQualification;
import com.hangcai.home.mapper.HcBannerMapper;
import com.hangcai.home.mapper.HcEquipmentMapper;
import com.hangcai.home.mapper.HcIntroStatMapper;
import com.hangcai.home.mapper.HcQualificationMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/api/home")
@RequiredArgsConstructor
public class AdminHomeController {

    private final HcBannerMapper bannerMapper;
    private final HcIntroStatMapper statMapper;
    private final HcQualificationMapper qualMapper;
    private final HcEquipmentMapper equipMapper;

    @GetMapping("/banners")
    public Result<List<HcBanner>> banners() {
        return Result.ok(bannerMapper.selectList(null));
    }

    @PostMapping("/banners")
    public Result<Void> addBanner(@RequestBody HcBanner banner) {
        bannerMapper.insert(banner);
        return Result.ok();
    }

    @PutMapping("/banners/{id}")
    public Result<Void> updateBanner(@PathVariable String id, @RequestBody HcBanner banner) {
        banner.setId(id);
        bannerMapper.updateById(banner);
        return Result.ok();
    }

    @DeleteMapping("/banners/{id}")
    public Result<Void> deleteBanner(@PathVariable String id) {
        bannerMapper.deleteById(id);
        return Result.ok();
    }

    @GetMapping("/stats")
    public Result<List<HcIntroStat>> stats() {
        return Result.ok(statMapper.selectList(null));
    }

    @PostMapping("/stats")
    public Result<Void> addStat(@RequestBody HcIntroStat stat) {
        statMapper.insert(stat);
        return Result.ok();
    }

    @PutMapping("/stats/{id}")
    public Result<Void> updateStat(@PathVariable String id, @RequestBody HcIntroStat stat) {
        stat.setId(id);
        statMapper.updateById(stat);
        return Result.ok();
    }

    @DeleteMapping("/stats/{id}")
    public Result<Void> deleteStat(@PathVariable String id) {
        statMapper.deleteById(id);
        return Result.ok();
    }

    @GetMapping("/qualifications")
    public Result<List<HcQualification>> qualifications() {
        return Result.ok(qualMapper.selectList(null));
    }

    @PostMapping("/qualifications")
    public Result<Void> addQual(@RequestBody HcQualification qual) {
        qualMapper.insert(qual);
        return Result.ok();
    }

    @PutMapping("/qualifications/{id}")
    public Result<Void> updateQual(@PathVariable String id, @RequestBody HcQualification qual) {
        qual.setId(id);
        qualMapper.updateById(qual);
        return Result.ok();
    }

    @DeleteMapping("/qualifications/{id}")
    public Result<Void> deleteQual(@PathVariable String id) {
        qualMapper.deleteById(id);
        return Result.ok();
    }

    @GetMapping("/equipment")
    public Result<List<HcEquipment>> equipment() {
        return Result.ok(equipMapper.selectList(null));
    }

    @PostMapping("/equipment")
    public Result<Void> addEquip(@RequestBody HcEquipment equip) {
        equipMapper.insert(equip);
        return Result.ok();
    }

    @PutMapping("/equipment/{id}")
    public Result<Void> updateEquip(@PathVariable String id, @RequestBody HcEquipment equip) {
        equip.setId(id);
        equipMapper.updateById(equip);
        return Result.ok();
    }

    @DeleteMapping("/equipment/{id}")
    public Result<Void> deleteEquip(@PathVariable String id) {
        equipMapper.deleteById(id);
        return Result.ok();
    }
}
