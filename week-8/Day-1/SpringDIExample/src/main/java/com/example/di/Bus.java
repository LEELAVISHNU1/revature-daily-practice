package com.example.di;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Bus {

	@Autowired
	private Engine engine;
	
	public void travel() {
		engine.start();
		System.out.println("Bus is running...");
	}
}
