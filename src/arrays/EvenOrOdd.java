package arrays;

import java.util.*;

public class EvenOrOdd {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int a = in.nextInt();
		
		if((a&1)==0) {
			System.out.println("Even");
		}else {
			System.out.println("odd");
		}
	}

}
