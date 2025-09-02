package DSA.com;

public class lab16 {
	public static boolean  isPrime(int n) {
		int count=0;
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				count++;
				break;
			}
		}
		if(count==0) {
			return true;
		}
		else {
			return false;
		}
	}


	public static void main(String[] args) {
		// check whether optimize prime number
		int n=21;
		boolean flag=isPrime(n);
		
		System.out.println(flag);
		
		
		
	
	
	}
}


