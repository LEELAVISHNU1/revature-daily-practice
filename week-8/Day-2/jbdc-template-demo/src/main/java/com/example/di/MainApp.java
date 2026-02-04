package com.example.di;

import java.util.List;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		StudentDao dao=context.getBean(StudentDao.class);
//		int count=dao.getStudentCount();
//		System.out.println("Total Students: "+count);
//		
//		int rows=dao.addStudent(3, "Krishna", 88);
//		System.out.println("Rows Inserted : "+rows);
//		
//		int rows1=dao.updateMarks(1, 95);
//		System.out.println("Rows Updated: "+rows1);
		
		List<Student> students=dao.getAllStudents();
		for(Student s:students) {
			System.out.println(s);
		}
		
	}
}
