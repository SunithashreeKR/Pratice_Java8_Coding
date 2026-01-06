package com.java8.programs;

import java.util.Arrays;
import java.util.List;

public class EvenNumber {

	public static void main(String[] args) {
		List<Integer> nums = Arrays.asList(12,34,20,10,33,21,55,15);
		nums.stream()
		.filter(n -> n%2 ==0)
		.forEach(System.out::println);
	}
}
