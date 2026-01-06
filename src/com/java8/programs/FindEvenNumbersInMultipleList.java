package com.java8.programs;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FindEvenNumbersInMultipleList {

	public static void main(String[] args) {
		List<Integer> list1 = List.of(2,3,4,5,6,7,8,9);
		List<Integer> list2 = List.of(20,21,22,23,24,25,26);
		List<Integer> list3 = List.of(51,62,53,54,55,56,57);
	
		List<Integer> evenNumbers = Stream.of(list1,list2,list3) //creates a sequential stream
				.flatMap(List::stream)  //converts Stream of Streams into a Single Stream
				.filter(n -> n%2==0) //removes unwanted elements
				.collect(Collectors.toList());
		System.out.println(evenNumbers);
	}
}
