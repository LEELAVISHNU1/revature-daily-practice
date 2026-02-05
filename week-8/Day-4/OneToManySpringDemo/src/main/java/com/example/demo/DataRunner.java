package com.example.demo;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataRunner implements CommandLineRunner {

	@Autowired
	private DepartmentRepository deptRepo;

	@Override
	public void run(String... args) throws Exception {

		Department dept=new Department();
		dept.setDeptName("IT");
		
		Employee e1=new Employee();
		e1.setName("Ravi");
		e1.setSalary(56000);
		
		Employee e2=new Employee();
		e2.setName("Anita");
		e2.setSalary(55500);
		
		e1.setDepartment(dept);
		e2.setDepartment(dept);
		
		dept.getEmployees().add(e1);
		dept.getEmployees().add(e2);
		
		deptRepo.save(dept);
		
		// Fetch
        Department d = deptRepo.findById(dept.getId()).get();

        System.out.println("Department: " + d.getDeptName());

        for(Employee emp : d.getEmployees()) {
            System.out.println(emp.getName() + " - " + emp.getSalary());
        }
	}

}
