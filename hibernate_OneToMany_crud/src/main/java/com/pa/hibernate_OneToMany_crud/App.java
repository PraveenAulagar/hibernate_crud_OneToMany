package com.pa.hibernate_OneToMany_crud;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.pa.entities.Course;
import com.pa.entities.Student;

public class App 
{
    public static void main( String[] args )
    {
       Configuration cfg= new Configuration();
       cfg.configure("/com/pa/config/hibernate.cfg.xml");
       
       SessionFactory sessionFactory= cfg.buildSessionFactory();
       Session session=sessionFactory.openSession();
       Transaction transaction=session.getTransaction();
       
       
       Course course= new Course();
       course.setCourseName("sql");
       course.setFees(5000);
       session.save(course);
       
       Course course2= new Course();
       course2.setCourseName("java");
       course2.setFees(10000);
       session.save(course2);
       
       Course course3= new Course();
       course3.setCourseName("advance_java");
       course3.setFees(15000);
       session.save(course2);
       session.save(course3);
       
       
       List<Course> courses=new ArrayList<>();
       courses.add(course);
       courses.add(course2);
       courses.add(course3);
       
//       Student student= new Student();
//       student.setName("praveen");
//       student.setAddress("nashik");
//       student.setCourses(courses);
       
//       Student student1= new Student();
//       student1.setName("durgesh");
//       student1.setAddress("pune");
//       student1.setCourses(courses);
       
       Student student2= new Student();
       student2.setName("naveen");
       student2.setAddress("mumbai");
       student2.setCourses(courses);
       
       
       
       try {
		transaction.begin();
		session.save(student2);
		transaction.commit();
		System.out.println("student saved successfully");
	} catch (Exception e) {
		transaction.rollback();
		e.printStackTrace();
		System.out.println("student not saved due to some error");
	}
       }
}
