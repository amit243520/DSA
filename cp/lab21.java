package DSA.com;
//count the digit of given number

public class lab21 {
	public static void main(String[] args) {
		int n=10000;
		int count =0;
		while(n!=0) {
			//int digit =n%10;
			count++;
			n=n/10;
		}
		System.out.println(count);
		
		
	
	
	}

}
