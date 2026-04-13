package Numbers;

public class SumOfAP {
	public static void main(String[] args) {
		int start = 2, d = 2, n =4;
		System.out.println(AP2(start,d,n));
	}
	
	static int AP1(int start, int d, int n) {
		int sum =0;
		for(int i=0; i<n;i++) {
			sum+=start;
			start+=d;
		}
		
		return sum;
	}
	
	static int AP2(int start, int d, int n) {
		int sum = (n/2)*((2*start)+((n-1)*d));
		return sum;
		
	}

}
