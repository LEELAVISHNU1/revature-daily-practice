package com.example.demo;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context =
	            new AnnotationConfigApplicationContext(AppConfig.class);

		UserDao dao=context.getBean(UserDao.class);
//		User user=new User(2,"Nani","nani@gmail.com",23);
//		dao.insertUser(user);
//		context.close();
//		
//		User user=dao.getUserById(1);
//		System.out.println(user.getName());
//		System.out.println(user.getEmail());
		
//		List<User> list=dao.getAllUsers();
//		for(User u:list) {
//			System.out.println(u.getName()+" - "+u.getEmail());
//		}
		
		User u=new User();
		u.setEmail("newemail@gmail.com");
		u.setAge(24);
		u.setId(1);
		
		int rows=dao.updateUser(u);
		System.out.println(rows);
		
	}
}
