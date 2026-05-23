package com.hangcai.common.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/admin/**")
                .addResourceLocations("classpath:/static/admin/");
    }

    @Controller
    static class AdminSpaController {
        @GetMapping({"/admin", "/admin/"})
        public String adminIndex() {
            return "forward:/admin/index.html";
        }

        @GetMapping("/admin/{path:[^\\.]*}")
        public String adminSpaForward() {
            return "forward:/admin/index.html";
        }

        @GetMapping("/admin/{path:[^\\.]*}/{subpath:[^\\.]*}")
        public String adminSpaForwardNested() {
            return "forward:/admin/index.html";
        }
    }
}
