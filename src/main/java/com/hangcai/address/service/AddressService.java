package com.hangcai.address.service;

import com.hangcai.address.dto.AddressDTO;
import com.hangcai.address.entity.HcAddress;

import java.util.List;

public interface AddressService {

    List<HcAddress> getList(String userId);

    void add(String userId, AddressDTO dto);
}
