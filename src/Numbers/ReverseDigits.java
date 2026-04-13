package Numbers;

public class ReverseDigits {
	public static void main(String[] args) {
		System.out.println(reverse(123456));
		
	}
	
	static int reverse(int n) {
		int m =0;
		
		while(n!=0) {
			m= (m*10) + n%10;
			n/=10;
		}
		
		return m;
	}

}
