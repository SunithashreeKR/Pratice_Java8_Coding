package com.java8.programs;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalClassDemo {

	public static void main(String[] args) {
		List<String> names = Arrays.asList("Anand","Ammu","Suni","Manu");
		 Optional<String> optional = names.stream()
		.filter(n -> n.startsWith("A"))
		.findFirst();
		
		 optional.ifPresent(n -> System.out.println("Name startes with A: "+ n));
		 
		 
		
//		.forEach(System.out::println);
	}
}
