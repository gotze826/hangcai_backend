package com.hangcai.consult.service.impl;

import com.hangcai.common.result.Result;
import com.hangcai.consult.dto.ConsultBookDTO;
import com.hangcai.consult.entity.HcConsultBooking;
import com.hangcai.consult.mapper.HcConsultBookingMapper;
import com.hangcai.consult.service.ConsultService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class ConsultServiceImpl implements ConsultService {

    private final HcConsultBookingMapper bookingMapper;

    @Override
    public Result<Map<String, String>> book(String userId, ConsultBookDTO dto) {
        HcConsultBooking booking = new HcConsultBooking();
        booking.setUserId(userId);
        booking.setName(dto.name());
        booking.setPhone(dto.phone());
        booking.setCompany(dto.company());
        booking.setTopic(dto.topic());
        booking.setDescription(dto.desc());
        booking.setStatus("已预约");
        bookingMapper.insert(booking);
        return Result.ok(Map.of("bookingId", booking.getId(), "status", "已预约"));
    }
}
