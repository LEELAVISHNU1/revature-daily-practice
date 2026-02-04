package com.example.demo;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FieldInjectionDemo1Application {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(FieldInjectionDemo1Application.class, args);
		MobilePhone mobilePhone=context.getBean(MobilePhone.class);
		mobilePhone.makeCall();
		
	}

}
