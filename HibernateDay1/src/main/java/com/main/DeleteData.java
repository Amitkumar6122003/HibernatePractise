package com.main;

import org.hibernate.Session;
import org.hibernate.cfg.Configuration;

import com.tka.Student;

public class DeleteData {

	public static void main(String[] args)
	{
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Student.class);
		
		org.hibernate.SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		org.hibernate.Transaction tr = ss.beginTransaction();
		
		int id =4;
		Student s1 = ss.get(Student.class,id);
		ss.delete(s1);
		System.out.println("Data is deleted...");
		tr.commit();
		ss.close();
	}
}
