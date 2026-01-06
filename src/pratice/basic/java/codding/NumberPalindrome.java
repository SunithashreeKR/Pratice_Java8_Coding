package pratice.basic.java.codding;

public class NumberPalindrome {

	public static void main(String[] args) {
		
		int num = 353;
		int copy = num;
		
		int rev =0;
		while(num!=0) {
			int temp = num%10;
			rev = rev*10+temp;
			num = num/10;
		}
		if(rev==copy) {
			System.out.println("Is a number palindrome");
		}else {
			System.out.println("IS not a number palindrome");
		}
		
	}
}
