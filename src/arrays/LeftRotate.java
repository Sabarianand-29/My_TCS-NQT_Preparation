package arrays;

import java.util.Arrays;

public class LeftRotate {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,7};
		int k =4;
		System.out.println(Arrays.toString(arr));
		RotateArr(arr, k);
		System.out.println(Arrays.toString(arr));
		
	}
	
	static void RotateArr(int[] arr, int k) {
		k = k%arr.length;
		int calc = arr.length-k;
		reverse(arr, 0, k-1);
		reverse(arr, k, arr.length-1);
		reverse(arr, 0, arr.length-1);
		
	}
	
	static void reverse(int[] arr, int start, int end) {
		while(start<=end) {
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			
			start++;
			end--;
		}
	

}}
