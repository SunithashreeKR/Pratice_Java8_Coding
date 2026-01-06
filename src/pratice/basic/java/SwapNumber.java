package pratice.basic.java;

public class SwapNumber {

	public static void main(String[] args) {
		int a = 1;
		int b = 2;
		//Swapping using 3rd valiable 
//		int c;
//		
//		
//		System.out.println("Before Swapping:"+ a + " " +b );
//		
//		c = a;
//		a = b;
//		b = c;
//		System.out.println("after Swapping:"+ a +" " + b);
		
//		Swapping without using 3rd variable
		System.out.println("Before Swapping:"+ a + " " +b );
		a = a+b; //  a = 3
		b = a -b; // 1-2 = 1
		a = a-b;//  3-1 = 2 
		System.out.println("after Swapping:"+ a +" " + b);
	}
}
