package DSA.com;

public class lab20 {
	//Print the perfect number from 1 to n
	public static boolean isPerfect(int n) {
		
		int sum=0;
		for(int i=1;i<=n/2;i++) {
			if(n%i==0) {
				sum+=i;
			}
		}
		if(sum==n)
			return true;
		else
			return false;
	}

	public static void main(String[] args) {
		int n=1000;
		for(int i=1;i<=n;i++) {
			if(isPerfect(i)) {
				System.out.println(i);
			}
		}
	
	
		
		
	
	
	}

}
