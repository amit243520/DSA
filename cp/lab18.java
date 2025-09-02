package DSA.com;

public class lab18 {
	public static boolean  isPrime(int n) {

		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				return false;
			}
		}
	return true;
	}


	public static void main(String[] args) {
		// check whether more optimize prime number
		int n=19;
		boolean flag=isPrime(n);
		
		System.out.println(flag);
		
		
		
	
	
	}
}


