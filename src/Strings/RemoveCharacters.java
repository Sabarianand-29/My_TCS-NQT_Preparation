package Strings;

public class RemoveCharacters {
	public static void main(String[] args) {
		System.out.println(AddAlp("take12% *&u ^$#forward"));
		System.out.println(AddAlp("Java&C++"));
		
	}
	
	static String AddAlp(String s) {
		StringBuilder ans = new StringBuilder();
		for(char ch: s.toCharArray()) {
			if(Character.isAlphabetic(ch)) {
				ans.append(ch);
			}
		}
		
		return ans.toString();
	}

}
