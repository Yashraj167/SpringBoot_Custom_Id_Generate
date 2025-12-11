package com.jsp.custom_id_gen.entity;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.GenericGenerators;

import com.jsp.custom_id_gen.config.EmpCustomId;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;


@Entity
public class Employee {
	@Id
	@GeneratedValue(generator = "emp_id")
	@GenericGenerator(name = "emp_id",type = EmpCustomId.class)
	String id;
	String name;
	double salary;
	public String getId() {
		return id;
	}
	public Employee()
	{
		
	}
	public Employee( String name, double salary) {
		super();
//		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	

}
