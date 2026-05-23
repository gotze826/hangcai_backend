package com.hangcai.mall.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("hc_service_category")
public class HcServiceCategory {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String name;
    private Integer sortNo;
    private Integer enabled;
}
