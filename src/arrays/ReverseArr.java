package arrays;

import java.util.*;

public class ReverseArr {
	public static void main(String[] args) {
		int[] arr = {4, 2, 8, 6, 15, 5, 9, 20};
		
		Arrays.sort(arr);
		
		for(int i=arr.length/2 , j=arr.length-1; i<j; i++,j--) {
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
		}
		
		System.out.println(Arrays.toString(arr));
	}

}
