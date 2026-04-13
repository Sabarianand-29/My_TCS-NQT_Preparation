package Strings;

public class CountOfVowels {
	public static void main(String[] args) {
		
		String s = "Take You Forward";
		String a = s.toLowerCase();
		int vowels =0, Consonants =0, WhiteSpaces=0;
		
		for(int i=0; i<a.length(); i++) {
			char ch = a.charAt(i);
			if(Character.isLetter(ch) && (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')){
				vowels++;
			}else if(Character.isLetter(ch)) {
				Consonants++;
			}else if(!Character.isLetterOrDigit(ch)) {
				WhiteSpaces++;
			}
				
		}
		
		System.out.println("Vowels = "+ vowels + "Consonants = "+ Consonants+ "WhiteSpaces = "+ WhiteSpaces);
		
	}
	
	

}
