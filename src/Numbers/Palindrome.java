package Numbers;

public class Palindrome {
	public static void main(String[] args) {
		int num = 4554;
		int original = num;
		int ans = 0;
		
		while(num!= 0) {
			ans = (ans*10)+(num%10);
			num/=10;
		}
		
		if(original/ans == 1) {
			System.out.println("It is Palindrome");
		}else {
			System.out.println("Not a Palindrome");
		}
	}

}
