package com.java8.programs;

import java.util.Arrays;
import java.util.List;

public class FindFirstElement {

	public static void main(String[] args) {

		List<String> str = Arrays.asList("A","D","B","D");
		System.out.println( str.stream().findFirst().orElse("Not found"));
			
//		List<Integer> num = Arrays.asList(12,54,87,5);
//		System.out.println( num.stream().findFirst().orElse(0));
		
	
	}
}
