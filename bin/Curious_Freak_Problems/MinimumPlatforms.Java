package Curious_Freak_Problems;
// https://www.geeksforgeeks.org/problems/minimum-platforms-1587115620/1?page=1&category=Greedy&sortBy=submissions

public class MinimumPlatforms{
	public int minPlatform(int arr[], int dep[]) {
        //  code here
        Arrays.sort(arr);
        Arrays.sort(dep);
        
        int i=0, j=0, n = arr.length;
        int count = 0, maxcount = 0;
        
        while(i<n && j<n){
            if(arr[i]<=dep[j]){
                count++;
                i++;
            }else{
                count--;
                j++;
            }
            maxcount = Math.max(maxcount, count);
        }
        
        return maxcount;
    }
	
}
