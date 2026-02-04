package com.example.demo;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class MyBean {

	//Constructor
	public MyBean() {
		System.out.println("1. Bean Constructor called");
	}
	
	//Init method
	@PostConstruct
	public void init() {
		System.out.println("3. @PostConstruct init method called.");
	}
	
	public void doWork() {
		System.out.println("Bean is doing work...");
	}
	
	//Destroy method
	@PreDestroy
	public void destroy() {
		System.out.println("5. @PreDestroy destroy method called");
	}
	
}
