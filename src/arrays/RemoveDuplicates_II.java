package arrays;

import java.util.*;

public class RemoveDuplicates_II {
	public static void main(String[] args) {
		int[] arr = {2,3,1,9,3,1,3,9};
		System.out.println(RemoveDup(arr));

	}
	
	static ArrayList<Integer> RemoveDup(int[] arr) {
		Set<Integer> seen = new HashSet<>();
		ArrayList<Integer> result = new ArrayList<>();
		int count =0;
		
		for(int i=0; i<arr.length; i++) {
			if(!seen.contains(arr[i])) {
				seen.add(arr[i]);
				result.add(arr[i]);
				count++;
			}
		}
		System.out.println(count);
		return result;
		
	}

}
