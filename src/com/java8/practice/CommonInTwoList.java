package com.java8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CommonInTwoList {

	public static void main(String[] args) {
		List<Integer> list1 = List.of(2,4,8,92,3,2);
		List<Integer> list2 = List.of(3,7,2,4,8,8);
		
		// Find Common Element is List
		List<Integer> common = list1.stream()
				.filter(list2::contains)//containes method is used to checck that element is exist or not
				.distinct() //remove duplicate elements
				.collect(Collectors.toList());
		System.out.println(common);
		
		
		//Highest Occurance Element is list 
		Map.Entry<Integer, Long> highestOccurance = list2.stream()
				.collect(Collectors.groupingBy(x ->x ,Collectors.counting()))
				.entrySet() //it returns the key & value set
				.stream() //Again we need to convert set into streams
				.max(Map.Entry.comparingByValue())
				.get();
		System.out.println("Highest ouucrance element: "+ highestOccurance.getKey());
		System.out.println("number of Occurance: "+ highestOccurance.getValue());
		
		//Find duplicate and count
		
		Map<Integer, Long> result = list1.stream()
				.collect(Collectors.groupingBy(Function.identity(), 
						Collectors.counting()));
		
		result.forEach((key,value) -> {
			if(value>1) {
				System.out.println("Dupliate Element is: "+key + " and count is " +value);
			}
		});
		
		//Convert to uppercase
		
		List<String> words = Arrays.asList("Suni","chinnu","Ammu");
		List<String> toUppercase = words.stream()
				.map(String::toUpperCase)
				.collect(Collectors.toList());
		System.out.println(toUppercase);
		
//		//Even Numbers
//		List<Integer> evenNumbers = list1.stream()
//				.filter(n->n%2==0)
//				.forEach(System.out::println);
		
		//Remove Duplicates without using distint keyword
		
		list1.stream()
		.collect(Collectors.toSet())
		.forEach(System.out::println);
				
	}
}
