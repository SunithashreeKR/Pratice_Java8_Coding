package com.java8.programs;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class HighesOccurancetElementInList {

	public static void main(String[] args) {
		
		List<Integer> list = List.of(3,5,9,21,3,9,5);
		Map.Entry<Integer, Long> result = list.stream()
				.collect(Collectors.groupingBy(x -> x,Collectors.counting()))
				.entrySet()
				.stream()
				.max(Map.Entry.comparingByValue())
				.get();
		System.out.println("Element with higest accurance: "+result.getKey());
		System.out.println("Number of occurance: "+result.getValue());
	}
}
