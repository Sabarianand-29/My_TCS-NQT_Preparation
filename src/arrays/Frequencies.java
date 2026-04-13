package arrays;

import java.util.*;

public class Frequencies {
	public static void main(String[] args) {
		int[] arr = {10,5,10,15,10,5};
		System.out.println(Arrays.toString(Maxfreq(arr)));
		
	}
	
	static void freq(int[] arr) {
		HashMap<Integer, Integer> map = new HashMap<>();
		
		for(int i=0; i<arr.length; i++) {
			map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
		}
		
		for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " " + entry.getValue());
		}
		
		
	}
	
	static Integer[] Maxfreq(int[] arr) {
		HashMap<Integer, Integer> map = new HashMap<>();
		Integer[] max = {0,0};
		for(int i=0; i<arr.length; i++) {
			map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
		}
		
		for(Map.Entry<Integer, Integer> entry : map.entrySet()) {
			if(entry.getValue()>=max[1]) {
				max = new Integer[]{entry.getKey(), entry.getValue()};
			}
		}
		
		return max;

}
}
