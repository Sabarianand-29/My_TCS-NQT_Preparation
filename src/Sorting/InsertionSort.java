package Sorting;

import java.util.Arrays;

public class InsertionSort {
	public static void main(String[] args) {
		int[] arr = {9,8,7,6,5,4,3,2,1};
		System.out.println(Arrays.toString(arr));
		insertionsort(arr);
		System.out.println(Arrays.toString(arr));
		
	}
	
	static void insertionsort(int[] arr) {
		for(int i=1; i<arr.length; i++) {
			int key = arr[i];
			int j = i-1;
			
			while(j>=0 && arr[j]>key) {
				arr[j+1] = arr[j];
				j=j-1;
			}
			
			arr[j+1] = key;
		}
	}

}
