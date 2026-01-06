package pratice.basic.java.codding;

public class ReverseAString {

	public static void main(String[] args) {
		String str = "Sunitha";
		String rev = "";
		
		for(int i = str.length()-1;i>=0;i--) {
			rev = rev+str.charAt(i);
		}
		System.out.println("Reverse a String: " +rev);
	}
}
