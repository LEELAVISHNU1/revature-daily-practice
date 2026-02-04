package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MobilePhone {

    private final FieldInjectionDemo1Application fieldInjectionDemo1Application;
	
	@Autowired
	private SimCard simCard;

    MobilePhone(FieldInjectionDemo1Application fieldInjectionDemo1Application) {
        this.fieldInjectionDemo1Application = fieldInjectionDemo1Application;
    }
	
	public void makeCall() {
		System.out.println(simCard.Connect());
		System.out.println("making call");
	}
}
