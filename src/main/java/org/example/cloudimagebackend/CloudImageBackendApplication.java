package org.example.cloudimagebackend;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@MapperScan("org.example.cloudimagebackend.mapper")
@EnableAspectJAutoProxy(exposeProxy = true)
public class CloudImageBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(CloudImageBackendApplication.class, args);
    }

}
