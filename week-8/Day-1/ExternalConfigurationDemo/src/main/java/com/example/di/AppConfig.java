package com.example.di;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan(basePackages="com.example.di")
@PropertySource("classpath:application.properties")
public class AppConfig {

}
