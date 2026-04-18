package AskedQuestions;

import java.util.*;
public class DiscountCalculator {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int amount = in.nextInt();
		double discount;
		if(amount<1000) {
			discount = 0.05;
		}else if(amount<5000){
			discount = 0.10;
		}else {
			discount = 0.15;
		}
		
		double finalAmount = amount * (1-discount);
		
		System.out.printf("%.2f", finalAmount);
		
		
	}

}
