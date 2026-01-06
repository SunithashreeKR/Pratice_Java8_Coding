package com.java8.programs;

import java.util.List;
import java.util.stream.Collectors;

public class CommonElementsBWTwoList {

	public static void main(String[] args) {
		
		List<Integer> arr1 = List.of(1,7,9,5,3,3,2,2);
		List<Integer> arr2 = List.of(9,4,3,2,1,1,4);
		
		List<Integer> common =  arr1.stream()
				.filter(arr2::contains)
				.distinct()
				.collect(Collectors.toList());
		System.out.println("common elemens: "+common);
		
	}
}
