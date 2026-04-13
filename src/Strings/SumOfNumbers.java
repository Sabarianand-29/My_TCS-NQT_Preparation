package Strings;

public class SumOfNumbers {
	public static void main(String[] args) {
		System.out.println(sum("1xyz23hjhj5678"));
		
	}
	
	static int sum(String s) {
		int sum =0, i=0;
		
		while(i<s.length()) {
			int num =0;
			while((i<s.length()) && Character.isDigit(s.charAt(i))) {
				num = (num*10)+(s.charAt(i++)-'0');
			}
			
			sum+=num;
			i++;
		}
		
		return sum;
	}

}
