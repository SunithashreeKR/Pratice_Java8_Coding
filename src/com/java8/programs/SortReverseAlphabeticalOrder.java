package com.java8.programs;

import java.util.Arrays;
import java.util.List;

public class SortReverseAlphabeticalOrder {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Anand", "Sunitha", "Meenakshi", "Manjunatha", "Bhavani");
		
		names.stream()
		.sorted((a,b) -> b.compareTo(a))
		.forEach(System.out::println);
	}
}

