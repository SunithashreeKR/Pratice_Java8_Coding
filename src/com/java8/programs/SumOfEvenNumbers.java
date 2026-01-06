package com.java8.programs;

import java.util.Arrays;
import java.util.List;

public class SumOfEvenNumbers {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Anand", "Sunitha", "Meenakshi", "Manjunatha", "Bhavani");
		
		int sum = Arrays.asList(1,2,3,4,5,6)
				.stream()
				.filter(n -> n%2 ==0)
				.mapToInt(n ->n)
				.sum();
		System.out.println(sum);
	}
}
