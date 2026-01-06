package com.java8.programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertUpperToLower_LowerToUpper {

	public static void main(String[] args) {
		List<String> list = Arrays.asList("Sunitha","Anand");
		List<String> result = list.stream()
				.map(name ->
				
						Arrays.stream(name.split(""))
						.map(ch -> ch.equals(ch.toUpperCase())
								? ch.toLowerCase()
										: ch.toUpperCase())
						.collect(Collectors.joining())
						)	
					.collect(Collectors.toList());
			System.out.println(result);			
	}
}