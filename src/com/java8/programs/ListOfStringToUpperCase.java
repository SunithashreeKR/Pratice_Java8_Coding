package com.java8.programs;

import java.util.Arrays;
import java.util.List;

public class ListOfStringToUpperCase {

	public static void main(String[] args) {
		List<String> str = Arrays.asList("suni","infy","java","developer");
		str.stream().map(String::toUpperCase).forEach(s -> System.out.print(s+ " "));
	}
}
