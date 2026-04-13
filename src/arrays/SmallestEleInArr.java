package arrays;

public class SmallestEleInArr {
	public static void main(String[] args) {
		// arr[] = {2,5,1,3,0}
		// 0
		
		int[] arr = {2,5,1,3,0};
		System.out.println(SmallestElement(arr));
		System.out.println(SmallestElement(new int[] {8, 10, 5, 7, 9}));
	}
	
	static int SmallestElement(int[] arr) {
		int min = Integer.MAX_VALUE;
		for(int i=0; i<arr.length; i++) {
			if(arr[i]<=min) {
				min = arr[i];
			}
		}
		
		return min;
	}
	
	static void SmallestIndex(int[] arr) {
		if(arr.length!=0) {
			int minInd = 0;
		for(int i=0; i<arr.length; i++) {
			if(arr[i]<=arr[minInd]) {
				minInd = i ;
			}
		}
		System.out.println(minInd);
		}
		

		
	}

}
