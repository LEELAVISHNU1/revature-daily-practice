package com.example.di;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {
	
	@Value("${employee.id}")
	private int id;
	
	@Value("${employee.name}")
	private String name;
	
	@Value("${employee.department}")
	private String department;
	
	@Value("${employee.salary}")
	private String salary;
	
	@Value("${company.name}")
    private String companyName;

    public void displayInfo() {
        System.out.println("Employee ID : " + id);
        System.out.println("Name        : " + name);
        System.out.println("Department  : " + department);
        System.out.println("Salary      : " + salary);
        System.out.println("Company     : " + companyName);
    }
}
