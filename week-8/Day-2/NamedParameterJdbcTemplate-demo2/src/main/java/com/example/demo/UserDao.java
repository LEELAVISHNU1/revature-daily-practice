package com.example.demo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserDao {
	
	@Autowired
	private NamedParameterJdbcTemplate template;
	
//	public void insertUser(User user) {
//		String sql="insert into users values(:id,:name,:email,:age)";
//		
//		Map<String, Object> params=new HashMap<>();
//		
//		params.put("id", user.getId());
//		params.put("name", user.getName());
//		params.put("email", user.getEmail());
//		params.put("age", user.getAge());
//		
//		template.update(sql, params);
//	}
	
	public void insertUser(User user) {
		String sql="Insert into users values(:id,:name,:email,:age)";
		template.update(sql, new BeanPropertySqlParameterSource(user));
	}
	
	public User getUserById(int id) {
		String sql="Select * from users where id=:id";
		Map<String,Object> params=new HashMap<>();
		params.put("id", id);
		return (User) template.queryForObject(sql, params, new UserRowMapper());
	}
	
	public List<User> getAllUsers(){
		String sql="Select * from users";
		return template.query(sql, new UserRowMapper());
	}
	
	public int updateUser(User user) {
		String sql="update users set email=:email, age=:age where id=:id";
		Map<String,Object> params=new HashMap<>();
		params.put("email", user.getId());
		params.put("age", user.getAge());
		params.put("id", user.getId());
		
		return template.update(sql, params);
	}
}
