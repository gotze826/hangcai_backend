package com.hangcai.consult.controller;

import com.hangcai.common.result.Result;
import com.hangcai.common.util.SecurityUtil;
import com.hangcai.consult.dto.ConsultBookDTO;
import com.hangcai.consult.service.ConsultService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/consult")
@RequiredArgsConstructor
public class ConsultController {

    private final ConsultService consultService;

    @PostMapping("/book")
    public Result<Map<String, String>> book(@Valid @RequestBody ConsultBookDTO dto) {
        return consultService.book(SecurityUtil.getCurrentUserId(), dto);
    }
}
