package com.ssma;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder; // 1. 임포트 추가
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer; // 2. 임포트 추가

@SpringBootApplication
public class SsmaHomepageApplication extends SpringBootServletInitializer { // 3. 상속 추가

    // 4. 외부 톰캣 구동을 위한 configure 메서드 추가
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(SsmaHomepageApplication.class);
    }

    public static void main(String[] args) {
        SpringApplication.run(SsmaHomepageApplication.class, args);
    }

}