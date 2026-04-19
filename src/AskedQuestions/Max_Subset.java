package AskedQuestions;

import java.util.*;

public class Max_Subset {
	static Map<String, Integer> dp = new HashMap<>();
	static int solve_dp(int[] arr, int index, int curr, int max) {
		if(curr>max) {
			return 0;
		}
		
		if(index==arr.length) {
			return curr;
		}
		
		if(dp.containsKey(index+""+curr)) {
			return dp.get(index+""+curr);
		}
		
		int include = solve_dp(arr, index+1, curr+arr[index], max);
		
		int exclude = solve_dp(arr, index+1, curr, max);
		
		int res = Math.max(include, exclude);
		
		dp.put(index+""+curr, res);
		
		return res;
	}
	
	static int solve(int[] arr, int index, int curr, int max) {
		if(curr>=max) {
			return 0;
		}
		
		if(index==arr.length) {
			return curr;
		}
		
		int include = solve(arr, index+1, curr+arr[index], max);
		
		int exclude = solve(arr, index+1, curr, max);
		
		return Math.max(include, exclude);
	}
	
	public static void main(String[] args) {
		int[] arr = {2,3,5,7};
		int max = 12;
		System.out.println(solve_dp(arr, 0, 0, max));
	}

}
