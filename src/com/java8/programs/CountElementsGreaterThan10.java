package com.java8.programs;

import java.util.Arrays;
import java.util.List;

public class CountElementsGreaterThan10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<Integer> nums = Arrays.asList(2,3,12,17,19,10);
		long count = nums.stream()
				.filter(n -> n>10)
				.count();
		System.out.println("count: "+ count);
	}

}
