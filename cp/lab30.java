package DSA.com;
//check whether the given number is strong or not

public class lab30 {
	public static long isfect(int n) {
		long fact = 1;
	    for(int i=1;i<=n;i++) {
	    	fact=fact*i;
	    }
	    return fact;
	}
	
	
	public static void main(String[] args) {
		int n=14;
		int copy=n;
		int sum=0;
		while(n!=0) {
			int digit = n%10;
			long temp=isfect(digit);
			sum+= temp;
			n=n/10;
			
		}
		System.out.println(sum==copy);
		
		
	
	
	}

}
