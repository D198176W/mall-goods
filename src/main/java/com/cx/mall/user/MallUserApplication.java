package com.cx.mall.user;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages = {"com.cx.mall.user.mapper"})
//@ComponentScan(basePackages = {"com.cx.mall "})
public class MallUserApplication {
    public static void main(String[] args) {
//       org.springframework.boot.SpringApplication.run(MallUserApplication.class, args);
       SpringApplication.run(MallUserApplication.class, args);

    }

}
