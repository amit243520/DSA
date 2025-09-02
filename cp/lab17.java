package DSA.com;
//print prime number from 1 to n rang

public class lab17 {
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
		int n=200;
		for(int i=50;i<=100;i++) {
			if(isPrime(i)) {
				System.out.print(i +" ");
			}
		}
		
		
		
	
	
	}
}


