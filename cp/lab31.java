package DSA.com;
//print strong number upto 1 to n

public class lab31 {
	public static long isfect(int n) {
		if(n==0 ||n==1)
			return 1;
		long fact = 1;
	    for(int i=1;i<=n;i++) {
	    	fact=fact*i;
	    }
	    return fact;
	}
public static boolean isStrong(int n) {
	int copy=n;
	int sum=0;
	while(n!=0) {
		int digit = n%10;
		long temp=isfect(digit);
		sum+= temp;
		n=n/10;
		
	}
	return (sum==copy);
	
}
	
	
	public static void main(String[] args) {
		int n=100000;
	for(int i=1;i<=n;i++) {
		if(isStrong(i)) {
			System.out.println(i);
		}
	}
	
	
	}

}
