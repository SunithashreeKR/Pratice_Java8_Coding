package pratice.basic.java;

public class PowerCalculator {

	public static void main(String[] args) {
		//2^3  2 = base , 3 = Exponentional
		int base = 2;
		int exp = 3;
		int product = 1;
		while(exp !=0) { //3!=0
			product = product*base;  //1*2 = 2
			exp--;		
		}
		System.out.println(product);
	}
}
