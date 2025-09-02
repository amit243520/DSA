

public class lab32 {
	//print the given number in reverse order

	public static void main(String[] args) {
		// Swap two number using third variable
		int n=56487;
		int rev=0;
		while(n>0) {
			int digit=n%10;
			rev=rev*10+digit;
			n=n/10;
		}
		System.out.println(rev);
	}

}
