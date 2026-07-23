package com.czb.bestpractice.provider;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@EnableDubbo(scanBasePackages = "com.czb.bestpractice.provider")
@SpringBootApplication(scanBasePackages = "com.czb.bestpractice.provider")
public class ProviderApplication {
    public static void main(String[] args) {
        ConfigurableApplicationContext ctx = SpringApplication.run(ProviderApplication.class, args);
    }
}
