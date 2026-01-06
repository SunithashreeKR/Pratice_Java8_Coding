package pratice.basic.java.codding;

public class SumOfEvenDigits {

	public static void main(String[] args) {
		
		int num = 123456;
		int even_digit = 0;
		
		while(num!=0) {
			int temp = num%10;
			if(temp%2==0) 
				even_digit = temp+even_digit;
				num = num /10;
			
			
		}
		System.out.println("Sum of even digits is:"+ even_digit);
	}
}
