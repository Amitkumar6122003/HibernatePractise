package com.tka;
    import jakarta.persistence.Column;
import jakarta.persistence.Entity;
	import jakarta.persistence.GeneratedValue;
	import jakarta.persistence.GenerationType;
	import jakarta.persistence.Id;
import jakarta.persistence.Table;

	@Entity
	@Table(name="studinfo")
	public class Student {
	    @Id
		@GeneratedValue(strategy = GenerationType.IDENTITY)
		private int stud_id;
		private int age;
		private String name;
		private String surname;

		@Column(name="address")
		private String city;
		

		public Student() {
			
		}
	    public int getStud_id() {
			return stud_id;
		}

		public void setStud_id(int stud_id) {
			this.stud_id = stud_id;
		}

		public int getAge() {
			return age;
		}

		public void setAge(int age) {
			this.age = age;
		}

		public String getSurname() {
			return surname;
		}
		public void setSurname(String surname) {
			this.surname = surname;
		}
		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getCity() {
			return city;
		}

		public void setCity(String city) {
			this.city = city;
			
		}
		@Override
		public String toString() {
			return "Student [stud_id=" + stud_id + ", age=" + age + ", name=" + name + ", surname=" + surname
					+ ", city=" + city + "]";
		}

		
	}
	
