package pratice.basic.java;

//Sum of Factorial

//Strong number means what ever i/p we are giving if we sum that i/p we will get same value then we can call strong number
public class StrongNumber {

	public static void main(String[] args) {
		int num = 145;
		int copy = num;  //Two compare the value
		int sum =0;  // To store the output value
		
		while(num!=0) {  
			int temp = num%10;  //To fetch the last value
			sum= sum+factorial(temp);  //Call the factorial method, get the fact value of that number and do summation
			num = num/10;  //To delete the last value
			
		}
		if(sum==copy) {  //(compare i/p and o/p)
			System.out.println("Is a strong number");
		}else {
			System.out.println("Is not a strong number");
		}
	}
	static int factorial(int temp) {  
	 int fact = 1;  
	 for(int i =1;i<=temp;i++) {  //checking the fact value
		 fact = fact*i;   //multiply the fact value
	 }
	 return fact;  
	}
}
