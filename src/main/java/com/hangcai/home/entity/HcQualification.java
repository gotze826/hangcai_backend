package com.hangcai.home.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("hc_qualification")
public class HcQualification {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String name;
    private String icon;
    private Integer sortNo;
    private Integer enabled;
}
