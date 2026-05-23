package com.hangcai;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.hangcai.**.mapper")
public class HangcaiApplication {
    public static void main(String[] args) {
        SpringApplication.run(HangcaiApplication.class, args);
    }
}
