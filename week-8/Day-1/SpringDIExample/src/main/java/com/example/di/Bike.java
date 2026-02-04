package com.example.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Bike {
	private Engine engine;
	
	@Autowired
	public void setEngine(Engine engine) {
		this.engine=engine;
	}
	
//	public void ride() {
//		engine.start();
//		System.out.println("Bike is running...");
//	}
}
