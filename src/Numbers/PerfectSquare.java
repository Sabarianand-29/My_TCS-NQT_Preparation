package Numbers;

public class PerfectSquare {
	public static void main(String[] args) {
		System.out.println(PSquare(28));
		System.out.println(PSquare(40));
		
	}
	
	static boolean PSquare(int n) {
		int sum =0;
		
		for(int i=1; i*i<=n;i++) {
			if(n%i==0) {
				if(i*i==n || i==1) {
					sum+=i;
				}else {
					sum+=i+ n/i;
				}
			}
		}
		
		return sum == n;
	}

}
