package com.example.demo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
	public static void main(String[] args) {
		System.out.println("Starting Spring Container...");
		
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		
		System.out.println("2. Bean created by Spring");
		
		MyBean bean=context.getBean(MyBean.class);
		bean.doWork();
		
		System.out.println("4. Closing Container");
		context.close();
	}
}
