package com.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.config.MyConfiguration;
import com.dao.StudentDao;
import com.model.Student;

public class App 
{
    public static void main( String[] args )
    {
    	ApplicationContext context = new AnnotationConfigApplicationContext(MyConfiguration.class);
    	
    	StudentDao sd = context.getBean(StudentDao.class);
    	
//    	Student s1 = new Student();
//    	s1.setName("mangesh");
//    	s1.setCity("shegaon");
//    	s1.setPercentage(71);
//    	System.err.println(sd.insertStudent(s1));
    	
//    	System.err.println(sd.deleteStudentById(1));
    	
//    	Student s = sd.findStudentById(10);
//    	System.err.println(s);
    	
//    	List<Student> list = sd.findAllStudent();
//    	for(Student s : list )
//    		System.err.println(s);
    	
    	Student s = sd.findStudentById(3);   
    	s.setName("Ajay");
    	System.out.println(sd.updateStudent(s));
    }
}
