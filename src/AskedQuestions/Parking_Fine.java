package AskedQuestions;

import java.util.Scanner;

public class Parking_Fine {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int hr = in.nextInt();
		
		if(hr<=2) {
			System.out.println(100);
		}else if(hr<=5) {
			System.out.println(50);
		}else {
			System.out.println(20);
		}
	}

}
