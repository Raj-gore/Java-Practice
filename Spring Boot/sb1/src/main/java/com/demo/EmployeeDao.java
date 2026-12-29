package com.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.model.Employee;

@Repository
public class EmployeeDao {

    @Autowired
    private JdbcTemplate jt;

    public int insertEmployee(Employee e) {
        String sql = "INSERT INTO Employee (name, designation, company, salary) VALUES (?, ?, ?, ?)";
        return jt.update(
                sql,
                e.getName(),
                e.getDesignation(),
                e.getCompany(),
                e.getSalary()
        );
    }
}