package com.kmbeast;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 项目启动类
 */
@MapperScan("com.kmbeast.mapper") // 保留MyBatis扫描Mapper的注解，没问题
@SpringBootApplication
public class PetAdoptApplication {
    // 修正1：参数改为Java标准的String[] args
    public static void main(String[] args) {
        // 修正2：直接传args，无需转字符串
        SpringApplication.run(PetAdoptApplication.class, args);
    }
}