package com.example.demo;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

@Component
@Scope(value="application",proxyMode=ScopedProxyMode.TARGET_CLASS)
public class GlobalCounterBean {
	private int totalVisits=0;
	
	public GlobalCounterBean() {
		System.out.println("GlobalCounterBean created only once");
	}
	
	public synchronized int increase() {
		return ++totalVisits;
	}
	
	public int getTotalVisits() {
		return totalVisits;
	}
}
