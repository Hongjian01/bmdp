package com.imooc.bmdp;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.imooc.bmdp.mapper")
public class BmdpApplication {
    public static void main(String[] args) {
        SpringApplication.run(BmdpApplication.class, args);
    }
}
