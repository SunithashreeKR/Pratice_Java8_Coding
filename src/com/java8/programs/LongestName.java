package com.java8.programs;

import java.util.Arrays;
import java.util.List;

public class LongestName {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Anand", "Sunitha", "Meenakshi", "Manjunatha", "Bhavani");
		
		String longest = names.stream()
				.max((a,b) -> a.length() - b.length())
				.get();
		
		System.out.println(longest);
	}
}
