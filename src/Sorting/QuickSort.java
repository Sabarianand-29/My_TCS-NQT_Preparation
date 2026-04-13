package Sorting;

import java.util.Arrays;
import java.util.*;

public class QuickSort {
	public static void main(String[] args) {
		int[] arr = {9,8,7,6,5,4,3,2,1,0,-1};
		System.out.println(Arrays.toString(arr));
		quicksort(arr, 0, arr.length-1);
		System.out.println(Arrays.toString(arr));
		
		LinkedList<Integer> a = new LinkedList<>();
		a.pop();
		
	}
	
	static void quicksort(int[] arr, int start, int end) {
		if(start<end) {
			int pi = sort(arr, start, end);
			
			quicksort(arr, start, pi-1);
			quicksort(arr, pi+1, end);
		}
		
	
	}
	
	static int sort(int[] arr, int start, int end) {
		int i=start-1;
		int pi = arr[end];
		
		for(int j=start; j<end;j++) {
			if(arr[j]<pi) {
				i++;
				
				int temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
		}
		
		int temp = arr[i+1];
		arr[i+1] = arr[end];
		arr[end] = temp;
		
		return i+1;
		
	}

}
