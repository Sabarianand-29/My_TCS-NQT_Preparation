package Numbers;

public class SumOfGP {
	public static void main(String[] args) {
		System.out.println(GP1(1,0.5,3));
		
	}
	
	static double GP1(double start, double d, double n) {
		double term = start, sum =start;
		
		for(int i=1; i<n; i++) {
			term*=d;
			sum+=term;
		}
		
		return sum;
		
	}

}
