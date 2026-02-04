package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CartController {
	@Autowired
	private SessionCartBean cartBean;

	@GetMapping("/add-item")
	public String addItem() {
		int count = cartBean.addItem();
		return "Items in cart = " + count;
	}

	@GetMapping("/cart-count")
	public String cartCount() {
		return "Current cart items=" + cartBean.getItemCount();
	}

}
