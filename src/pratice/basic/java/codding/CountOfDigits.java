package pratice.basic.java.codding;

public class CountOfDigits {

	public static void main(String[] args) {
		
		int num = 1234567;
		int count = 0;
		while(num!=0) {
			num = num/10;
			 count++;
		}
		System.out.println("Count of number:"+ count);
	}
}
