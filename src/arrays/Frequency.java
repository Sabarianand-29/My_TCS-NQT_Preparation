package arrays;

import java.util.*;

public class Frequency {
	public static void main(String[] args) {
		int[] arr = {1,1,2,3,4,4,5,2};
		System.out.println(Arrays.toString(freq(arr)));
	}
	
	static int[] freq(int[] arr) {
		Map<Integer, Integer> map = new HashMap<>();
		int[] dup = new int[arr.length];
		
		for(int i=0; i<arr.length; i++) {
			map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
		}
		
		int i=0;
		
		for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
			if(entry.getValue() > 1) {
				dup[i++] = entry.getKey();
			}
		}
		
		return dup;
	}

}
