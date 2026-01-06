package pratice.basic.java;

public class NumberPalindrome {


		public static void main(String[] args) {
			
			int num = 345;
			int copy = num;
			
			int rev= 0;
			
			while(num!=0) {
				int temp = num%10;
				rev = rev*10+temp;
				num = num/10;
			}
			if(copy==rev) {
				System.out.println("This is a number palindrome");
			}else {
				System.out.println("This is not a  number palindrome");
			}
		}
	}

