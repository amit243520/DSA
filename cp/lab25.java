package DSA.com;
//sum of foures of the digit of given number

public class lab25 {
	public static void main(String[] args) {
		int n=123;
		int sum =0;
		while(n!=0) {
			int digit =n%10;
			sum+=digit*digit*digit*digit;
			n=n/10;
		}
		System.out.println(sum);
		
		
	
	
	}

}
