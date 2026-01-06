package pratice.basic.java;

public class StringPalindromeUsingStringBuilder {

	public static void main(String[] args) {
		String str = "MADAM";
		String rev = new StringBuilder(str).reverse().toString();
		if(str.equals(rev)) {
			System.out.println("Is a String Palindrome");
		}else {
			System.out.println("Is not a String Palindrome");
		}
	}
}
