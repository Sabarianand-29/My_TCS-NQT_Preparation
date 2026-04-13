package Sorting;

import java.util.Arrays;

public class MergeSort {
	public static void main(String[] args) {
		int[] arr = {9,8,7,6,5,4,3,2,1,0,-1};
		System.out.println(Arrays.toString(arr));
		merge(arr, 0, arr.length-1);
		System.out.println(Arrays.toString(arr));
		
		
	}
	
	static void merge(int[] arr, int start, int end) {
		if(start>=end) {
			return;
		}
		
		int mid = start + (end-start)/2;
		
		merge(arr, start, mid);
		merge(arr, mid+1, end);
		
		sort(arr, start, end, mid);
	}
	
	static void sort(int[] arr, int start, int end, int mid) {
		
		int n1 = mid-start+1;
		int n2 = end-mid;
		
		int[] l = new int[n1];
		int[] r = new int[n2];
		
		for(int i=0; i<n1; i++) {
			l[i]=arr[start+i];
		}
		
		for(int i=0; i<n2; i++) {
			r[i]=arr[mid+i+1];
		}
		
		int i=0, j=0, k=start;
		
		while(i<n1 && j<n2) {
			if(l[i]<=r[j]) {
				arr[k++] = l[i++];
			}else{
				arr[k++]=r[j++];
			}
		}
		
		
		while(j<n2) {
			arr[k++] = r[j++];
		}
		
		while(i<n1) {
			arr[k++] = l[i++];
		}
	}

}
