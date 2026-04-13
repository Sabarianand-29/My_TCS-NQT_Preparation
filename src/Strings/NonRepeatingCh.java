package Strings;

import java.util.*;

public class NonRepeatingCh {
	public static void main(String[] args) {
		System.out.println(npc("google"));
		
	}
	
	static ArrayList<Character> npc(String s) {
		HashMap<Character, Integer> map = new HashMap<>();
		ArrayList<Character> ch = new ArrayList<>();
		
		for(int i=0; i<s.length(); i++) {
			map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
		}
		
		for(Map.Entry<Character, Integer> entry : map.entrySet()) {
			if(entry.getValue()==1) {
				ch.add(entry.getKey());
			}
		}
		
		return ch;
		
	}

}
