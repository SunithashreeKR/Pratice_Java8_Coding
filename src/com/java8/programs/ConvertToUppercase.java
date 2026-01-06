package com.java8.programs;

import java.util.Arrays;
import java.util.List;

public class ConvertToUppercase {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Anand", "Sunitha", "Meenakshi", "Manjunatha", "Bhavani");
		
		names.stream()
		.map(String::toUpperCase)
		.forEach(System.out::print);
	}
}
