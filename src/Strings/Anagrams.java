package Strings;

import java.util.*;

public class Anagrams {
	public static void main(String[] args) {
		String a = "ABC";
		String b = "cab";
		
		System.out.println(anagram(a.toLowerCase(), b.toLowerCase()));
		
	}
	
	static boolean anagram(String a, String b) {
		int[] check = new int[26];
		for(int i=0; i<a.length(); i++) {
			check[a.charAt(i)-'a']++;
		}
		
		for(int i=0; i<b.length(); i++) {
			check[b.charAt(i)-'a']--;
		}
		
		for(int i : check) {
			if(i!=0)
				return false;
		}
		
		return true;
	}

}
