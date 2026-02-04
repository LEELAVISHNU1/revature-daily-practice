package com.example.di;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
//		Car car=context.getBean(Car.class);
//		car.drive();
		
		Bike bike=context.getBean(Bike.class);
//		bike.ride();
		
//		Bus bus=context.getBean(Bus.class);
//		bus.travel();
		
		
	}
}
