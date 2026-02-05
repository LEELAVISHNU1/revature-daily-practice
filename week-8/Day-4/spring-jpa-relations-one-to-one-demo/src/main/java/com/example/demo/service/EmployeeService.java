package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Employee;
import com.example.demo.entity.EmployeeProfile;
import com.example.demo.repo.EmployeeRepository;

import jakarta.transaction.Transactional;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository empRepo;
	
	public EmployeeService(EmployeeRepository empRepo) {
		this.empRepo=empRepo;
	}
	
	public Employee createEmployeeWithProfile(String name,String email,String phone,String address) {
		Employee employee=new Employee(name,email);
		EmployeeProfile profile=new EmployeeProfile(phone, address);
		
		employee.setProfile(profile);
		return empRepo.save(employee);
	}
	
	public List<Employee> getAll() {
		return empRepo.findAll();
	}

	public Employee getById(Long id) {
		return empRepo.findById(id).orElseThrow(() -> new RuntimeException("Employee Not Found : " + id));
	}
	
	public void deleteById(Long id)
	{
		empRepo.deleteById(id);
	}
	
	@Transactional
	public Employee updateEmployeeWithProfile(Long id,String name,String email,String phone,String address) {
		Employee employee=empRepo.findById(id)
				.orElseThrow(()->new RuntimeException("Employee not found with id: "+id));
		
		employee.setName(name);
		employee.setEmail(email);
		
		EmployeeProfile profile=employee.getProfile();
		if(profile==null) {
			profile=new EmployeeProfile();
			employee.setProfile(profile);
		}
		
		profile.setPhone(phone);
		profile.setAddress(address);
		
		return empRepo.save(employee);
	}
}
