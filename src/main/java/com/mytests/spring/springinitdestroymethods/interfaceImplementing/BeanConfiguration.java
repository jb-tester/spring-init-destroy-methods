package com.mytests.spring.springinitdestroymethods.interfaceImplementing;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class BeanConfiguration {


    @Bean
    public BeanImplementingInterfaces beanImplementingInterfaces() {
        return new BeanImplementingInterfaces();
    }
}
