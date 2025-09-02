package DSA.com;
//sum of cubes of the digit of given number

public class lab26 {
	public static void main(String[] args) {
		int n=123;
		int sum =0;
		while(n!=0) {
			int digit =n%10;
			sum+=digit*digit*digit;
			n=n/10;
		}
		System.out.println(sum);
		
		
	
	
	}

}
