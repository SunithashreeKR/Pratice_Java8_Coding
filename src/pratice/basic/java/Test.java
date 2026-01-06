package pratice.basic.java;

import java.util.Scanner;

public class Test {
 
	public static void main(String[] args) {
//	
//		String name = "AnandKumar";
//		String rev = "";
//		for(int i = name.length()-1;i>=0;i--) {
//			rev= rev+ name.charAt(i)+" ";
//		}
//		System.out.println(rev);
//		
////		for(int i=10; i>=1;i--) {
////			System.out.print(i + " ");
////		}
//		
////		Swap Numbers
//		
//		int a =10;
//		int b = 20;
//		
//		System.out.println("Before Swapping:"+a + b);
//		
//		int t = a;
//		a =b;
//		b = t;
//		
//		System.out.println("After Swapping:"+ a + b);
//		
//		
//		
//	}
//}

//i =10  10>=1 true so i =10 after -- i = 9


Scanner scan = new Scanner(System.in);
System.out.println("Enter the number");

int num = scan.nextInt();

int sum =0;
while(num!=0) {
	int temp = num%10;
	sum+=temp;
	num/=10;
}

System.out.println(sum);
	}
}

