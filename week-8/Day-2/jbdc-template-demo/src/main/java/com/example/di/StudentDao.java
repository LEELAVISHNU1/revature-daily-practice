package com.example.di;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDao {

    private final JdbcTemplate jdbcTemplate;

    public StudentDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int getStudentCount() {

        String sql = "SELECT COUNT(*) FROM students";

        return jdbcTemplate.queryForObject(sql, Integer.class);
    }
    
    public int addStudent(int id,String name,int marks) {
    	String sql="insert into students values (?,?,?)";
    	return jdbcTemplate.update(sql,id,name,marks);
    }
    
    public int updateMarks(int id,int newMarks) {
    	String sql="update students set marks=? where id=?";
    	return jdbcTemplate.update(sql,newMarks,id);
    }
    
    public List<Student> getAllStudents(){
    	String sql="select * from students";
    	return jdbcTemplate.query(sql, (rs,rowNum)->
    			new Student(
    					rs.getInt("id"),
    					rs.getString("name"),
    					rs.getInt("marks")
    					)
    			);
    }
}
