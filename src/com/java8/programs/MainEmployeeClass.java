package com.java8.programs;

import java.util.List;
import java.util.stream.Collectors;

public class MainEmployeeClass {

	public static void main(String[] args) {
		List<Employee> list = List.of(new Employee (1,"suni","Ec",56888),
				new Employee(2,"Ani","IS",98231),
				new Employee(3,"Yashu","IS",49999));
		List<String> emp =  list.stream()
				.filter(e-> e.getSalary()>50000)
				.map(Employee::getName)
		.collect(Collectors.toList());
		System.out.println(emp);
	}
}
