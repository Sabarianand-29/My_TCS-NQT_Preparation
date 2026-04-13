package Numbers;

public class MaxMinDigit {
	public static void main(String[] args) {
		mxmn(23004);
		
	}
	
	static void mxmn(int n) {
		int min = Integer.MAX_VALUE;
		int max = Integer.MIN_VALUE;
		
		while(n!=0) {
			int digit = n%10;
			max = Math.max(max, digit);
			min = Math.min(min, digit);
			
			n/=10;
		}
		
		System.out.println(min);
		System.out.println(max);
		
	}

}
