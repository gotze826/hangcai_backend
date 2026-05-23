package com.hangcai.news.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

@Data
@TableName("hc_news_category")
public class HcNewsCategory {

    @TableId(type = IdType.ASSIGN_UUID)
    private String id;

    private String name;
    private Integer sortNo;
    private Integer enabled;
}
