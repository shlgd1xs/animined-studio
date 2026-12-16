package com.animindstudio;

import com.animindstudio.config.DatabaseBootstrapInitializer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * @title        AnimindStudioServerApplication.java
 * @author       zhenglin.cn.cq@gmail.com
 * @description  Animind Studio Java服务端入口
 * @createTime   2026-06-24 10:36:00
 */
@SpringBootApplication
@EnableScheduling
public class AnimindStudioServerApplication {

    /**
     * 服务端启动入口
     *
     * @param args String[] 启动参数
     */
    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(AnimindStudioServerApplication.class);
        application.addInitializers(new DatabaseBootstrapInitializer());
        application.run(args);
    }
}
