package com.java8.programs;

import java.util.Arrays;
import java.util.List;

public class NameStartWithMethod {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Anand", "Sunitha", "Meenakshi", "Manjunatha", "Bhavani");
		
		names.stream()
		.filter(n -> n.startsWith("M"))
		.forEach(System.out::println);
	}
}
