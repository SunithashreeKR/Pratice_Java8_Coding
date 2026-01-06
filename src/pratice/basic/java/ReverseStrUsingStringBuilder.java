package pratice.basic.java;

public class ReverseStrUsingStringBuilder {

	public static void main(String[] args) {
		String str = "SuniChinnu";
		String rev = new StringBuilder(str).reverse().toString();
		System.out.println("Original String: "+ str);
		System.out.println("Reverse String: "+ rev);
	}
}
