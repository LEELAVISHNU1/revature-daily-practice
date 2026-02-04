package com.example.demo;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;
import org.springframework.web.context.WebApplicationContext;

@Component
@Scope(value=WebApplicationContext.SCOPE_REQUEST,proxyMode=ScopedProxyMode.TARGET_CLASS)
public class RequestCounterBean {

	private int count;
	
	public RequestCounterBean() {
		System.out.println("New RequestCounterBean created");
	}
	
	public int increment() {
		return ++count;
	}
}
