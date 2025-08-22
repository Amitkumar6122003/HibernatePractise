package com.tka;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
@Entity

public class Department {// one
   
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int emp_id;
	private String dept_name;
	
	
	@OneToMany(mappedBy = "dept")
	private List<Employee> emp;


	public int getEmp_id() {
		return emp_id;
	}


	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}


	public String getDept_name() {
		return dept_name;
	}


	public void setDept_name(String dept_name) {
		this.dept_name = dept_name;
	}


	public List<Employee> getEmp() {
		return emp;
	}


	public void setEmp(List<Employee> emp) {
		this.emp = emp;
	}


	public Department() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Department(int emp_id, String dept_name, List<Employee> emp) {
		super();
		this.emp_id = emp_id;
		this.dept_name = dept_name;
		this.emp = emp;
	}


	@Override
	public String toString() {
		return "Department [emp_id=" + emp_id + ", dept_name=" + dept_name + ", emp=" + emp + "]";
	}

}
