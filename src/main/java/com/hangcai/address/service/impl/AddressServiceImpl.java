package com.hangcai.address.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.hangcai.address.dto.AddressDTO;
import com.hangcai.address.entity.HcAddress;
import com.hangcai.address.mapper.HcAddressMapper;
import com.hangcai.address.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final HcAddressMapper addressMapper;

    @Override
    public List<HcAddress> getList(String userId) {
        return addressMapper.selectList(
                new LambdaQueryWrapper<HcAddress>()
                        .eq(HcAddress::getUserId, userId)
                        .orderByDesc(HcAddress::getIsDefault)
                        .orderByDesc(HcAddress::getCreatedAt));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(String userId, AddressDTO dto) {
        if (dto.isDefault()) {
            addressMapper.update(null,
                    new LambdaUpdateWrapper<HcAddress>()
                            .eq(HcAddress::getUserId, userId)
                            .set(HcAddress::getIsDefault, 0));
        }

        HcAddress address = new HcAddress();
        address.setUserId(userId);
        address.setName(dto.name());
        address.setPhone(dto.phone());
        address.setProvince(dto.province());
        address.setCity(dto.city());
        address.setDistrict(dto.district());
        address.setDetail(dto.detail());
        address.setIsDefault(dto.isDefault() ? 1 : 0);
        addressMapper.insert(address);
    }
}
