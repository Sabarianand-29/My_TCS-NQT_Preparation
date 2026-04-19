package AskedQuestions;

import java.util.*;

public class SoldiersArrangement {
	public static void main(String[] args) {
	int n = 4;
	int r = 4;
	int end = 3;
	int[][] dp = new int[n+1][r+1];
	for(int[] arr : dp) {
		Arrays.fill(arr, -1);
	}
	
	Map<String, Integer> map = new HashMap<>();
	
	System.out.println(solve_hashmap(1,1,n, r, end, map));
	
	}
	
	static int solve(int pos, int prev, int n, int r, int end) {
		if(pos==n) {
			return (prev==end) ? 1 : 0;
		}
		
		int count = 0;
		
		for(int val=1; val<=r; val++) {
			if(val!=prev) {
				count += solve(pos+1, val, n, r, end);
			}
		}
		
		return count;
	}
	
	static int solve_dp(int pos, int prev, int n, int r, int end, int[][] dp) {
		if(pos==n) {
			return (prev==end) ? 1 : 0;
		}
		
		if(dp[pos][prev]!=-1) {
			return dp[pos][prev];
		}
		
		int count = 0;
		
		for(int val=1; val<=r; val++) {
			if(val!=prev) {
				count += solve_dp(pos+1, val, n, r, end, dp);
			}
		}
		
		dp[pos][prev] = count;
		
		return dp[pos][prev];
	}
	
	static int solve_hashmap(int pos, int prev, int n, int r, int end, Map<String, Integer> map) {
		if(pos==n) {
			return (prev==end) ? 1 : 0;
		}
		
		if(map.containsKey(pos+""+prev)) {
			return map.get(pos+""+prev);
		}
		
		int count = 0;
		
		for(int val=1; val<=r; val++) {
			if(val!=prev) {
				count += solve_hashmap(pos+1, val, n, r, end, map);
			}
		}
		
		map.put(pos+""+prev, count);
		
		return map.get(pos+""+prev);
	}
	
	

}
