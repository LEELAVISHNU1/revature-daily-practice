package com.example.demo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Component
public class StudentDao {
	private NamedParameterJdbcTemplate namedJdbcTemplate;
	
	public StudentDao(NamedParameterJdbcTemplate namedJdbcTemplate) {
		this.namedJdbcTemplate=namedJdbcTemplate;
	}
	
	public int addStudent(Student student) {
		String sql="Insert into students values(:id,:name,:marks)";
		
		Map<String,Object> params=new HashMap<>();
		
		params.put("id", student.getId());
		params.put("name", student.getName());
		params.put("marks", student.getMarks());
		
		return namedJdbcTemplate.update(sql, params);
	}
}
