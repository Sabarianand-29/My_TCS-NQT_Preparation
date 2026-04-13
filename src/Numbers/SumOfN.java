package Numbers;

import java.util.*;

public class SumOfN {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int a = in.nextInt();
		System.out.println(sum(a));
	}
	
	static int sum(int n) {
		if(n==1) {
			return 1;
		}
		
		return n + sum(n-1);
	}

}
