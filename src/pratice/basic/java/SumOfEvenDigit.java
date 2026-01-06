package pratice.basic.java;

public class SumOfEvenDigit {

	public static void main(String[] args) {
		int num = 12345678;
		int sum =0;
		while(num!=0)
		{
			int temp = num%10;
			if(temp%2==0) 
				sum+=temp;
			    num/=10;
			
		}
		System.out.println(sum);
	}
}
