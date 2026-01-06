package com.java8.programs;

import java.util.Arrays;
import java.util.List;

public class SquareOfNumber {

	public static void main(String[] args) {
		List<Integer> nums = Arrays.asList(2,3,4,5,6);
		nums.stream()
		.map(n -> n*n)
		.forEach(System.out::println);
	}
}
