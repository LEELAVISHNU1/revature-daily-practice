package com.example.demo;

import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Component;

@Component
@Scope(value="session",proxyMode=ScopedProxyMode.TARGET_CLASS)
public class SessionCartBean {
	private int itemCount=0;
	
	public SessionCartBean() {
		System.out.println("New SessionCartBean Created...");
	}
	
	public int addItem() {
		return ++itemCount;
	}
	
	public int getItemCount() {
		return itemCount;
	}
}
