package com.example.demo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.demo.StudentDao;


public class MainApp {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		StudentDao dao=context.getBean(StudentDao.class);
		Student s=new Student(4,"Ravi",92);
		int rows=dao.addStudent(s);
		System.out.println(rows);
 	}
}
