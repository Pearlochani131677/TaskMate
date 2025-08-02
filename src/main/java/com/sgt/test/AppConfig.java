package com.sgt.test;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {
    @Bean       //registering a bean
    public Car car(){
        return new Car();
    }

    @Bean
    public Bike bike(){
        return new Bike();
    }
}
