package com.demo;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.dao.StudentDao;
import com.model.Student;

public class App {
    public static void main(String[] args) {
    	try (ClassPathXmlApplicationContext context =
    	         new ClassPathXmlApplicationContext("bean.xml")) {
            StudentDao sd = context.getBean(StudentDao.class);

//            Student s1 = new Student();
//            s1.setName("RIshiKesh");
//            s1.setCity("Buldana ");
//            s1.setPercentage(81);
//
//            System.out.println(sd.insertStudent(s1));
            
            
//            int rows = sd.deleteStudentById(2);
//            System.out.println("Rows deleted: " + rows);
            
            Student s1 = sd.findStudentById(1);
            System.err.println(s1);
        }
    }
}