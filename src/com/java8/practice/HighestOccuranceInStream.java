package com.java8.practice;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HighestOccuranceInStream {

	public static void main(String[] args) {
		List<Integer> numList = List.of(3,5,7,3,5,1,9,3,7,0);
	
		Map.Entry<Integer, Long> result = numList.stream()
				.collect(Collectors.groupingBy(x -> x,Collectors.counting()))
				.entrySet()
				.stream()
				.max(Map.Entry.comparingByValue())
				.get();
		System.out.println("Element with higest occurance: "+ result.getKey());
		System.out.println("Number of occurance: "+result.getValue());
		
	}
}
