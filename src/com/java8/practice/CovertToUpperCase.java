package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CovertToUpperCase {

	public static void main(String[] args) {
		List<String> words = Arrays.asList("Suni","Chinnu","Suni","Ammu");
		
		List<String> toUppercase = words.stream()
				.map(String::toUpperCase)
				.distinct()
				.collect(Collectors.toList());
		System.out.println("Before upper case: "+words);
		System.out.println("After Uppercase: "+ toUppercase);
				
	}
}
