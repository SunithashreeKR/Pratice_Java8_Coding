package com.java8.programs;

import java.util.Arrays;
import java.util.List;

public class SkipFrist2Elements {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Anand", "Sunitha", "Meenakshi", "Manjunatha", "Bhavani");
		
		names.stream()
		.skip(2)
		.forEach(System.out::println);
	}
}
