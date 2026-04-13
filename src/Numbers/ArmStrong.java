package Numbers;

public class ArmStrong {
	public static void main(String[] args) {
		System.out.println(armstrong(351));
		
	}
	
	static boolean armstrong(int a) {
		int l = String.valueOf(a).length(), temp = a, ans = 0;
		while(a>0) {
			int digit = a%10;
			 ans = ans + (int)(Math.pow((digit), l));
			a/=10;
		}
		
		return temp==ans;
		
		
	}

}
