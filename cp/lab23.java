package DSA.com;
//sum of the digit of given number

public class lab23 {
	public static void main(String[] args) {
		int n=123456789;
		int sum =0;
		while(n!=0) {
			int digit =n%10;
			sum+=digit;
			n=n/10;
		}
		System.out.println(sum);
		
		
	
	
	}

}
