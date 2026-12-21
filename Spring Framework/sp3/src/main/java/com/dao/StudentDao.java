package com.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import com.model.Student;
import com.model.StudentRowMapper;

public class StudentDao {
	private JdbcTemplate j;
	public void setJ(JdbcTemplate j) {
		this.j=j;
	}
//	public int insertStudent(Student s1) {
//	    String sql = "insert into Student(name, city, percentage) values(?, ?, ?)";
//	    return j.update(sql, s1.getName(), s1.getCity(), s1.getPercentage());
//	}

//	public int deleteStudentById(int id) {
//		String sql = "delete from Student where id = ?";
//		return j.update(sql,id);
//	}
	
	public Student findStudentById(int id)
	{
		String sql = "select id,name,city,percentage from student where id = ?";
		List<Student> list = j.query(sql, new StudentRowMapper(),id);
		
		return(list.isEmpty()?null:list.get(0));
	}
}

