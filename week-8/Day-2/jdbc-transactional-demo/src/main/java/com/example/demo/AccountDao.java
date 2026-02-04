package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AccountDao {

	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public void withdraw(int id,double amount) {
		String sql="Update account set balance=balance-? where id=?";
		jdbcTemplate.update(sql,amount,id);
	}
	
	public void deposit(int id,double amount) {
		String sql="Update account set balance=balance+? where id=?";
		jdbcTemplate.update(sql,amount,id);
	}
}
