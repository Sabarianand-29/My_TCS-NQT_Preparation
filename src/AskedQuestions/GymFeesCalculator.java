package AskedQuestions;

import java.util.*;

public class GymFeesCalculator {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int months = in.nextInt();
		
		if(months<=0) {
			System.out.println("Invalid Input");
		}else if(months<=1) {
			System.out.println("Cost : 2000");
		}else if(months<=3) {
			System.out.println("Cost : 5000");
		}else if(months<=6) {
			System.out.println("Cost : 9000");
		}else {
			System.out.println("Cost : 15000");
		}
	}
	
	

}
