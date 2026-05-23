package com.hangcai.consult.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("hc_consult_booking")
public class HcConsultBooking {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String userId;
    private String name;
    private String phone;
    private String company;
    private String topic;
    private String description;
    private String status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
