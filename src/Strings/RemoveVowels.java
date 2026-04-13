package Strings;

public class RemoveVowels {
	public static void main(String[] args) {
		String s = "Take You forward";
		String a = s.toLowerCase();
		
		StringBuilder ans = new StringBuilder();
		int i=0;
		
		while(i<a.length()) {
			char ch = a.charAt(i);
			while(Character.isLetter(ch)&&(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')) {
				ch = a.charAt(++i);
			}
			
			ans.append(a.charAt(i++));
		}
		
		System.out.println(ans);
	}

}
