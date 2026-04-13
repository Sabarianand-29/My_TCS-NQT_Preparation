package Strings;

public class StringReverse {
	public static void main(String[] args) {
		System.out.println(Reverse("Sabarianand"));
		
	}
	
	static String Reverse(String s) {
		char[] sArr = s.toCharArray();
		int start =0, end = s.length()-1;
		
		while(start<=end) {
			char temp = sArr[start];
			sArr[start] = sArr[end];
			sArr[end] = temp;
			
			start++;
			end--;
		}
		
		return new String(sArr);
	}

}
