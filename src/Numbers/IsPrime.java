package Numbers;

public class IsPrime {
	public static void main(String[] args) {
		int n =7;
		int factors = 0;
		
		for(int i=1; i*i<n; i++) {
			if(n%i==0) {
				factors++;
				
				if(n/i !=i) {
					factors++;
				}
			}
		}
		
		if(factors==2) {
			System.out.println(n + " is a prime number");
		}else {
			System.out.println(n + " is not a prime number because its factor is "+ factors);
		}
	}

}
