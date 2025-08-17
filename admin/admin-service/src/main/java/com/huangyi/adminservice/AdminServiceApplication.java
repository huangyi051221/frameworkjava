package com.huangyi.adminservice;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.amqp.RabbitAutoConfiguration;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@Slf4j
@SpringBootApplication(exclude = RabbitAutoConfiguration.class)
@MapperScan("com.huangyi.**.mapper")
public class AdminServiceApplication {
    public static void main(String[] args) {
       SpringApplication.run(AdminServiceApplication.class, args);
    }
}