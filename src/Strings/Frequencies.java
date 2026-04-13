package Strings;

import java.util.*;

public class Frequencies {
	public static void main(String[] args) {
		String s = "takeuforward";
		
//		HashMap<Character, Integer> map = new HashMap<>();
//		
//		for(int i=0; i<s.length(); i++) {
//			map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
//		}
//		
//		for(Map.Entry<Character, Integer> entry : map.entrySet()) {
//			System.out.print(entry.getKey()+ ""+ entry.getValue()+ " ");
//		}
		
		int[] arr = new int[26];
		for(int i=0; i<s.length(); i++) {
			arr[s.charAt(i)-'a']++;
		}
		
		for(int i=0; i<26;i++) {
			if(arr[i]!=0) {
			System.out.print(""+(char)(i+'a') + arr[i] + " ");
			}
		}
		
	}
	
	

}
