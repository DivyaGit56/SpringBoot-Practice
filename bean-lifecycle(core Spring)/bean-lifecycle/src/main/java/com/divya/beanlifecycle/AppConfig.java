package com.divya.beanlifecycle;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

@Configuration
@ComponentScan(basePackages = "com.divya.beanlifecycle")
public class AppConfig {

    //initMethod is used to specify the method to be called after the bean is initialized. In this case, the start() method of CartService will be called after the bean is created and dependencies are injected.
    @Bean(initMethod = "start")
    public CartService cartService(){
        return new CartService();
    }
}