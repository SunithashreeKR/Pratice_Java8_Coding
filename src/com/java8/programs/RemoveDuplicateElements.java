package com.java8.programs;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveDuplicateElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> num = Arrays.asList("RAM","SAM","RAM","DAM");
		num.stream()
		.distinct()
		.forEach( s-> System.out.print(s+ " "));

//	Set<String> set = new HashSet<>();
//  num.stream()
//  .filter(set::add)
//  .forEach(System.out::println);
		
}
}