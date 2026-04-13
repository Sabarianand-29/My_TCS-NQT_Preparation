package Strings;

public class RemoveSpaces {
	public static void main(String[] args) {
		System.out.println(RSpace("S a b a ri a    nan   d"));
		
	}
	
	static String RSpace(String s) {
		int i =0;
		StringBuilder ans = new StringBuilder();
		while(i<s.length()) {
			while((i<s.length()) && s.charAt(i)!=' ') {
				ans.append(s.charAt(i++));
			}
			i++;
		}
		
		return new String(ans);
	}

}
