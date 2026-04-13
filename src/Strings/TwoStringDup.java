package Strings;

import java.util.*;

public class TwoStringDup {
	public static void main(String[] args) {
		System.out.println(dup("abcdef", "cefz"));
		
	}
	
	static String dup(String a, String b) {
		HashSet<Character> Set = new HashSet<>();
		StringBuilder sb = new StringBuilder();
		
		for(char ch: b.toCharArray()) {
			Set.add(ch);
		}
		
		for(char ch : a.toCharArray()) {
			if(!Set.contains(ch)) {
				sb.append(ch);
			}
		}
		
		return new String(sb);
		
	}

}
