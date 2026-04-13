package arrays;

import java.util.*;

public class Reverse {
	public static void main(String[] args) {
		
		int[] arr = {1,2,8,6,4,9};
		
		System.out.println(Arrays.toString(arr));
		
		int left=0, right = arr.length-1;
		
		while(left<=right) {
			int temp = arr[right];
			arr[right] = arr[left];
			arr[left] = temp;
			
			left++;
			right--;
		}
		
		System.out.println(Arrays.toString(arr));
		
	}

}
