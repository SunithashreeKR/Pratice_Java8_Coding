package java8.using.collections;

public class SumOfDigitsJava8 {
    public static void main(String[] args) {

        int num = 123456;

        // Convert number to String, then use chars() to create an IntStream
        int sum = String.valueOf(num)      // "123456"
                    .chars()               // IntStream of ASCII codes of each char
                    .map(c -> c - '0')     // convert ASCII '1','2',... to numeric 1,2,...
                    .sum();                // sum all digits

        System.out.println("Sum of digits: " + sum);
    }
}
