package Strings;

public class RemoveBrackets {
	public static void main(String[] args) {
		System.out.println(Rbrackets("a+((b-c)+d)"));
		System.out.println(Rbrackets("(((a-b))+c)"));
		
	}
	
	static String Rbrackets(String s) {
		char[] sArr = s.toCharArray();
		StringBuilder ans = new StringBuilder();
		for(char ch : sArr) {
			if(!(ch=='(' || ch==')')) {
				ans.append(ch);
			}
		}
		
		return new String(ans);
	}

}
