package com.main;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;

import com.mysql.cj.Query;
import com.mysql.cj.protocol.Resultset.Type;
import com.tka.Student;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
public class FetchAllRecord {

	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure();
		cfg.addAnnotatedClass(Student.class);
		
		org.hibernate.SessionFactory sf = cfg.buildSessionFactory();
		Session ss = sf.openSession();
		org.hibernate.Transaction tr = ss.beginTransaction();
		 
		HibernateCriteriaBuilder hcb = ss.getCriteriaBuilder();
		CriteriaQuery<Object> cb = hcb.createQuery();
		Root<Student> root= cb.from(Student.class);
		cb.select(root);
		
		jakarta.persistence.Query query = ss.createQuery(cb);
		List<Student> list =((jakarta.persistence.Query) query).getResultList();
		
		for(Student student:list)
		{
			System.out.println(student);
		}
		}
	}


