package com.java8.programs;

import java.util.stream.IntStream;

public class Factorial {

	public static void main(String[] args) {
	int num =5;
	long factorial = IntStream.rangeClosed(1, num)
			.reduce(1, (a,b) -> a*b); //reduce() is used to combine all the elements of stream into a single result using binary operations
	System.out.println("Factotial number of: "+ num + " is "+ factorial);
		
	}

}
