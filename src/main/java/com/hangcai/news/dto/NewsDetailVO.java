package com.hangcai.news.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class NewsDetailVO extends NewsListVO {
    private String author;
    private String contentHtml;
    private String content;
}
