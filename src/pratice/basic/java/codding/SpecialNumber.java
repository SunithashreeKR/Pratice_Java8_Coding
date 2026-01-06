package pratice.basic.java.codding;

public class SpecialNumber {

	public static void main(String[] args) {
		
		int num = 29;
		int copy = num;
		int n1 = num%10;  //29%10  rem = 9  
		int n2 = num/10;  //29/10 q= 2
		
		int sn = n1+n2+n1*n2;   // 9+2+9*2  = 11+18 = 29
		if(copy==sn) {
			System.out.println("Is a special number:"+ copy);
		}else {
			System.out.println("IS not a special number");
		}
	}
}
