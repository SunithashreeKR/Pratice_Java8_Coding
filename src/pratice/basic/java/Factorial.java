package pratice.basic.java;

import java.util.stream.IntStream;

public class Factorial {

	public static void main(String[] args) {
		int n = 5;  // You can change this number to test other factorials
		// Using Java 8 Stream to calculate factorial
		 long factorial = IntStream.rangeClosed(1, n)   // 1, 2, 3, ..., n
                 .reduce(1, (a, b) -> a * b); // Multiply all numbers
		 System.out.println("Factorial of " + n + " is: " + factorial);
	}
}
