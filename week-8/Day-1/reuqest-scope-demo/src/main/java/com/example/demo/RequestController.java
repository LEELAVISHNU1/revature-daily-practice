package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class RequestController {
	
	@Autowired
	private RequestCounterBean requestCounterBean;
	
	@GetMapping("/request-test")
	@ResponseBody
	public String handleRequest() {
		int value=requestCounterBean.increment();
		return "Request Count= "+value;
	}
}
