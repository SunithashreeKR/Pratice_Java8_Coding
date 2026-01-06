package com.java8.programs;

public class Employee {

	private Integer id;
	private String name;
	private String department;
	private int salary;
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	public Employee(Integer id, String name, String department, int salary) {
		
		this.id = id;
		this.name = name;
		this.department = department;
		this.salary = salary;
	}
	public Employee() {
	
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", department=" + department + ", salary=" + salary + "]";
	}
	
}
