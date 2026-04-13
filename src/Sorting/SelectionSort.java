package Sorting;

import java.util.Arrays;

public class SelectionSort {
	public static void main(String[] args) {
		int[] arr = {13,46,24,52,20,9};
		System.out.println(Arrays.toString(arr));
		selectionsort(arr);
		System.out.println(Arrays.toString(arr));
		
		
	}
	
	static void selectionsort(int[] arr) {
		for(int i=0; i<arr.length;i++) {
			int minIndex =i;
			for(int j=i; j<arr.length;j++) {
				if(arr[j]<arr[minIndex]) {
					minIndex =j;
				}
			}
			
			int temp = arr[i];
			arr[i] = arr[minIndex];
			arr[minIndex] = temp;
		}
	}

}
