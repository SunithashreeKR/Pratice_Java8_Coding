package com.java8.programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class RemoveDuplicatesWithoutUsingDistint {

	public static void main(String[] args) {

    List<Integer> nums = Arrays.asList(1,2,2,3,4,4);
    nums.stream()
    .collect(Collectors.toSet())  //Set removes duplicates
    .forEach(System.out::println);
	}
}
