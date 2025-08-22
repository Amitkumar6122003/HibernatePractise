package com.service;

import com.dao.StudentDao;
import com.entity.Student;

public class StudentService {
    
	public void InsertData(Student s)
	{
		StudentDao sd =new StudentDao();
		sd.insertData(s);
	}
}
