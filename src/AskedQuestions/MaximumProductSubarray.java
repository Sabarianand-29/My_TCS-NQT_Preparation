package AskedQuestions;

public class MaximumProductSubarray {
	public static void main(String[] args) {
		int[] nums = {2, 3, -2, 4};
		
		int max = nums[0];
		int min = nums[0];
		int ans = nums[0];
		
		for(int i=1; i<nums.length; i++) {
			int tempMin = Math.min(min, 
					Math.min(min*nums[i], max*nums[i]));
			
			int tempMax = Math.max(max, 
					Math.min(min*nums[i], max*nums[i]));
			
			max = tempMax;
			min = tempMin;
			
	
			
			ans = Math.max(ans, max);
		}
		
		System.out.println(ans);
		
	}

}
