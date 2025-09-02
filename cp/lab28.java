package DSA.com;
//check whether a given number is Arm Strong or not 

public class lab28 {
	public static boolean isArmStrong(int n) {
		int temp=n;
		int sum =0;
		while(n!=0) {
			int digit =n%10;
			sum+=digit*digit*digit;
			n=n/10;
		}
		if(sum==temp)
			return true;
		else
			return false;
	}
	public static void main(String[] args) {
		int n=1000;
		for(int i=1;i<=n;i++) {
			if(isArmStrong(i)) {
				System.out.println(i);
			}
		}
		
		
		
	
	
	}

}
