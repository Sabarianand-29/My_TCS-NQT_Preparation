package Numbers;

public class ZerosToOnes {
	public static void main(String[] args) {
		System.out.println(conversion(204));
		
	}
	
	static int conversion(int n) {
		int ans =0;
		while(n>0) {
			int digit = n%10;
			
			if(digit==0) {
				ans=(ans*10) + 1;
			}else {
				ans=(ans*10)+digit;
			}
			
			n/=10;
		}
		
		return ans;
	}

}
