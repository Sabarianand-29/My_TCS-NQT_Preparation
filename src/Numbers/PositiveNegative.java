package Numbers;

public class PositiveNegative {
	public static void main(String[] args) {
		int a = 22;
		
		if((a>>31) == 0) {
			System.out.println("It is positive");
		}else {
			System.out.println("It is negative");
		}
		
	}

}
