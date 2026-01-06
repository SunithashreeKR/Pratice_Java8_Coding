package pratice.basic.java;

public class ReverseEachWordinaString {

	public static void main(String[] args) {
	
		String str = "Welcome to Java"; //Original word
		
//		String[] words = str.split(" "); //Splitting string into world
		String[] words = str.split("\\s");
		String reverseword = "";  //Creating an empty string
		
//		for(String w :words) {  //Welcome , To ,,Java  it will store in w
//			String reverseword = "";
//			
//			for(int i = w.length()-1;i>=0;i--) { //Welcome  /To
//				reverseword = reverseword+w.charAt(i);
//				
//			}
//			reverString = reverString+reverseword+" ";//emoclew oT avaJ
//		    }
//		System.out.println(reverString);
//	
		
		//Reverse a word
//		for(int i = words.length-1;i>=0;i--) {
//			reverString = reverString + words[i];
//			if(i !=0) {   //Add space only b/w words
//				reverString = reverString + " ";
//			}
//			
//		}
//		
//		//print reversed sentnace
//		System.out.println(reverString);
		
		//Another method
		
		for(String w:words) {
			StringBuilder sb = new StringBuilder();
			sb.reverse(); //avaJ
			reverseword = reverseword+sb.toString()+" ";  
		}
		System.out.println(reverseword);
}
	
}
