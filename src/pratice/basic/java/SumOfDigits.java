package pratice.basic.java;

//Sum Of a Digits in a given number
public class SumOfDigits {
	public static void main(String[] args) {
		
		int num = 123456; // 21
		int sum = 0;  
		
		while(num!= 0) {
			int temp = num%10; // 123456 % 10 = remainder =6/ 12345%10 rem = 5/ 1234%10,rem = 4 / 123%10, rem =3 /12%10, rem = 2 / 1%10 ,Rem =1
			sum+=temp;  //0+6 ,sum = 6  / 6+5 = 11 / 11+4 = 15 / 15+3 =18 / 18+2 = 20 / 20+1 = 21 (sum = sum+temp)
			num/=10;  // 123456/10 , num = 12345  / 12345/10, Q = 1234 / 1234/10, Q =123/ 123/10, Q =12 / 12/10, Q =1 /1/10, Q = 0  (num = num/10)
			
			
		}
		
		System.out.println(sum);
	}

}
