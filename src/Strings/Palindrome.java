package Strings;

public class Palindrome {
	public static void main(String[] args) {
		System.out.println(IsPalindrome("abcdcba", 0));
		
	}
	
	static boolean IsPalindrome(String s, int i) {
		if(i>=s.length()/2) {
			return true;
		}
		
		if(s.charAt(i)!=s.charAt(s.length()-1-i)) {
			return false;
		}
		
		return IsPalindrome(s, i+1);


}
}
