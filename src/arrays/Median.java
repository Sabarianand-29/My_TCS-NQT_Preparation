package arrays;

import java.util.*;

public class Median {
	public static void main(String[] args) {
		
		int[] arr= {2,5,1,7};
		
		Arrays.sort(arr);
		
		if(arr.length%2==0) {
			int ind1 = arr.length/2;
			int ind2 = ind1-1;
			
			System.out.println((double)(arr[ind1]+arr[ind2])/2);
		}else {
			System.out.println(arr[arr.length/2]);
		}
		
	}

}
