package com.zeyu.zeyupicturebackend;

import org.apache.shardingsphere.spring.boot.ShardingSphereAutoConfiguration;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication(exclude = {ShardingSphereAutoConfiguration.class})
@EnableAsync
@MapperScan("com.zeyu.zeyupicturebackend.mapper")
@EnableAspectJAutoProxy(exposeProxy = true)
public class ZeyuPictureBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(ZeyuPictureBackendApplication.class, args);
    }

}
