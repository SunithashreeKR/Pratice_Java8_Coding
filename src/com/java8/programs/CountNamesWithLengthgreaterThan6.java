package com.java8.programs;

import java.util.Arrays;
import java.util.List;

public class CountNamesWithLengthgreaterThan6 {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Anand", "Sunitha", "Meenakshi", "Manjunatha", "Bhavani");
		
		long count = names.stream()
				.filter(n -> n.length()>6)
				.count();
		System.out.println(count);
	}
}
