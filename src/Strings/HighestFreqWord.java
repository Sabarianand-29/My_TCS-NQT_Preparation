package Strings;

import java.util.*;

public class HighestFreqWord {
	public static void main(String[] args) {
		System.out.println(answer("cameron blue" ));
		
	}
	
	static String answer(String s) {
		int len = s.length(), maxWord = 0, currWord =0;
		String ans = "-1";
		
		HashMap<Character, Integer> map = new HashMap<>();
		
		for(int left =0; left<len;) {
			int right = left +1;
			
			while(right<len && s.charAt(right)!=' ') {
				map.put(s.charAt(right), map.getOrDefault(s.charAt(right), 0)+1);
				right++;
			}
			currWord =0;
			
			for(Integer key : map.values()) {
				if(key>1) {
					currWord++;
				}
			}
			
			if(currWord>maxWord) {
				maxWord = currWord;
				ans = s.substring(left, right);
			}
			
			map = new HashMap<>();
			left = right+1;
		}
		
		return ans;
	}

}
