package pratice.basic.java;

public class StringPalindrome {


	public static void main(String[] args) {
		String name = "Suni";
		String rev = "";
		
		for(int i =name.length()-1;i>=0;i--) {
			rev = rev+name.charAt(i);
		}
		if(name.equals(rev))
			
		System.out.println("This is a String Palindrome");
		else {
			System.out.println("This is a not String Palindrome");
		}
		
	}
}