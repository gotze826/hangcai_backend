package com.hangcai.home.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("hc_intro_stat")
public class HcIntroStat {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String label;
    private String value;
    private Integer sortNo;
    private Integer enabled;
}
