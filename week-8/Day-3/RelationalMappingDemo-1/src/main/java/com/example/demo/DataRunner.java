package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataRunner implements CommandLineRunner {

	@Autowired
	private EmployeeRepository empRepo;
	
	@Override
	public void run(String... args) throws Exception {
		
		Address add=new Address();
		add.setCity("Vijayawada");
		add.setState("Karnataka");
		
		Employee emp=new Employee();
		emp.setName("Vishnu");
		emp.setAddress(add);
		
		empRepo.save(emp);
		
		Employee emp1=empRepo.findById(emp.getId()).get();
		
		System.out.println("Name: "+emp1.getName());
		System.out.println("City: "+emp1.getAddress().getCity());
		System.out.println("State: "+emp1.getAddress().getState());
	}

}
