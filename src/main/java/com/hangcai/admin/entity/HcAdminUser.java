package com.hangcai.admin.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("hc_admin_user")
public class HcAdminUser {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String username;
    private String password;
    private String name;
    private String role;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;
}
