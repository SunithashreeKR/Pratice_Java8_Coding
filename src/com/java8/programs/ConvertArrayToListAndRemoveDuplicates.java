package com.java8.programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertArrayToListAndRemoveDuplicates {

	public static void main(String[] args) {
		int[] arr = {2,3,4,42,1,1};
		List<Integer> list = Arrays.stream(arr)
				.boxed() //used in Streams to convert a primitive stream into a stream of wrapper (object) types.
				.distinct()
				.collect(Collectors.toList());
		System.out.println(list);
	}
}
