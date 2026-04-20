package AskedQuestions;

public class MinimumRotations {
	public static void main(String[] args) {
		int[] arr1 = {1,2,3,4,5};
		int[] arr2 = {3,4,5,1,2};
		System.out.println(minRotations(arr1, arr2));
		
	}
	
	static int minRotations(int[] arr1, int[] arr2) {
		int leftRot = -1;
		int rightRot = -1;
		
		for(int i=0; i<arr1.length; i++) {
			if(leftRot==-1 && isMatch(arr1, arr2, i)) {
				leftRot = i;
			}
			
			if(rightRot==-1 && isMatch(arr1, arr2, i)) {
				rightRot = i;
			}
		}
		
		return Math.min(leftRot, rightRot);
		
	}

	static boolean isMatch(int[] arr1, int[] arr2, int start) {
		for(int j=0; j<arr1.length; j++) {
			if(arr1[(j+start)%arr1.length] != arr2[j]) {
				return false;
			}
		}
		
		return true;
	}

}
