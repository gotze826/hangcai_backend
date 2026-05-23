package com.hangcai.user.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("hc_user")
public class HcUser {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String openid;
    private String name;
    private String avatar;
    private String phone;
    private String company;
    private String role;
    private String certType;
    private String status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
