package Numbers;

public class Fraction {
	public static void main(String[] args) {
		
	}
	
	static int gcd(int a, int b) {
		if(b==0) {
			return 0;
		}
		
		return gcd(b, a%b);
	}
	
	static void addFractions(int num1, int den1, int num2, int den2) {
		int lcm = (den1*den2)/gcd(den1, den2);
		
		int newNum1 = num1*(lcm/den1);
		int newNum2 = num2*(lcm/den2);
		
		int resultNum = newNum1 + newNum2;
		int resultDen = lcm;
	}

}
