package pratice.basic.java.codding;

public class ReverseEachWordinaString {

	public static void main(String[] args) {
		
		String str = "Welcome To Java"; //Original String
		
		String[] words = str.split(" ");  //Splitting string in words
		
		String reverseString = "";
		
		for(String w:words) {
			String reverseword = "";
			
			for(int i =w.length()-1;i>=0;i--) { //Welcome
 				reverseword = reverseword+w.charAt(i);
			}
			
			reverseString = reverseString+reverseword + " ";  //emoclew
		}
		
		System.out.println(reverseString.trim());
//		
//		String str = "Welcome to Java";
//		String[] words = str.split("\\s");
//		
//		String reverseword = "";
//		
//		for(String w:words) {  //Welcome
//			StringBuilder sb = new StringBuilder();
//			sb.reverse();  //emoclew
//			
//			reverseword = reverseword+sb.toString()+ " "; //emoclew
//			
//		}
//		
	}

}
