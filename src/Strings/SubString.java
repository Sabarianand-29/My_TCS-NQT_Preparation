package Strings;

public class SubString {
	public static void main(String[] args) {
		System.out.println(substring("take u forward", "forward"));
	}
	
	static int substring(String a, String b) {
		if(a.length()<b.length()) {
			return -1;
		}
		int a1 = a.length();
		int b1 = b.length();
		
		int i=0;
		while(i<a1) {
			int j=0;
			while((i<a1 && j<b1 ) && (a.charAt(i)==b.charAt(j))) {
				i++;
				j++;
			}
			
			if(j==b1) {
				return i-j;
			}
			i++;
		}
		
		return -1;
	}

}
