package com.demo;

import com.model.Employee;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class App {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(App.class, args);

        EmployeeDao ed = context.getBean(EmployeeDao.class);

        Employee e = new Employee();
        e.setName("Ajit Patil");
        e.setCompany("tcs");
        e.setDesignation("angular developer");
        e.setSalary("12000");

        System.out.println(ed.insertEmployee(e));
    }
}