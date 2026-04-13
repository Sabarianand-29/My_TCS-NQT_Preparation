package arrays;

import java.util.*;

public class RemoveDuplicates {
	public static void main(String[] args) {
		int[] arr = {1,1,2,2,2,3,3};
		System.out.println(CountDup2(arr));
		System.out.println(Arrays.toString(arr));
		
		
	}
	
	static int CountDup1(int[] arr) {
		Set<Integer> a = new HashSet<>();
		
		int index =0;
		
		for(int i : arr) {
			if(!a.contains(i)) {
				a.add(i);
				
				arr[index] = i;
				
				index++;
			}
		}
		
		Arrays.fill(arr, index, arr.length, 0);
		
		return index;
	}
	
	static int CountDup2(int[] arr) {
		int i =0, count =1;
		for(int j=0; j<arr.length; j++) {
			if(arr[i]==arr[j]) {
				continue;
			}else {
				arr[++i] = arr[j];
				count++;
			}
		}
		
		Arrays.fill(arr, count, arr.length, 0);
		
		return count;
	}

}
