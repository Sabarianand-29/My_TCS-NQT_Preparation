package arrays;

import java.util.Arrays;

public class InsertingElements {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,7};
		System.out.println(Arrays.toString(arr));
		System.out.println(Arrays.toString(insertbegin(56,arr)));
		System.out.println(Arrays.toString(insertEnd(56,arr)));
	}
	
	static int[] insertbegin(int e, int[] arr) {
		int[] newArr = new int[arr.length+1];
		for(int i=0; i<arr.length; i++) {
			newArr[i+1] = arr[i];
		}
		
		newArr[0] = e;
		
		return newArr;
	}
	
	static int[] insertEnd(int e, int[] arr) {
		int[] newArr = new int[arr.length+1];
		for(int i=0; i<arr.length;i++) {
			newArr[i] = arr[i];
		}
		
		newArr[newArr.length-1] = e;
		
		return newArr;
	}

}
