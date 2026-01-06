package com.java8.programs;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortAList {

	public static void main(String[] args) {
		List<Integer> nums = Arrays.asList(2,6,3,4,1);
		
//		nums.stream()
//		.sorted()
//		.forEach(System.out::println);
		
		//Without using sorted method
		
//		Collections.sort(nums);
//		nums.forEach(System.out::println);
		
		
		
		 // Bubble sort logic
        for (int i = 0; i < nums.size(); i++) {
            for (int j = i + 1; j < nums.size(); j++) {

                if (nums.get(i) > nums.get(j)) {
                    // swap numbers
                    int temp = nums.get(i);
                    nums.set(i, nums.get(j));
                    nums.set(j, temp);
                }
            }
        }
        nums.forEach(System.out::println);
	}
}
