package com.java8.programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicatesNumbers {

	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(2,4,5,1,3,9,2,2,4);
		List<Integer> unique = list.stream() //
		.distinct()
		.collect(Collectors.toList());
		System.out.println("Original List:"+ list);
		System.out.println("After Remove duplicate: "+ unique);
	}
}
