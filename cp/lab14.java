package DSA.com;

public class lab14 {

	public static void main(String[] args) {
		// count the divisibles of given number
		int n=50;
		int count=2;
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				count++;
			}
		}
		System.out.println(count);
		
		
		
	
	
	}

}
