package Curious_Freak_Problems;

// https://www.geeksforgeeks.org/problems/largest-number-in-k-swaps-1587115620/1?page=1&category=Backtracking&sortBy=submissions
public class LargestNumberInKswaps {
	 String ans;
	    public String findMaximumNum(String s, int k) {
	        ans = s;
	        helper(s, 0, k);
	        return ans;
	    }
	    
	    void helper(String s, int index, int k){
	        if(k==0 || index>=s.length()){
	            return;
	        }
	        char maxChar = s.charAt(index);
	        
	        for(int i=index; i<s.length(); i++){
	            if(s.charAt(i)>maxChar){
	                maxChar=s.charAt(i);
	            }
	        }
	        
	        if(maxChar!=s.charAt(index)){
	            k--;
	        }
	        
	        for(int i=index; i<s.length(); i++){
	            if(s.charAt(i)==maxChar){
	                s = swap(s, i, index);
	                if(s.compareTo(ans)>0){
	                    ans = s;
	                }
	                helper(s, index+1, k);
	                s = swap(s, i, index);
	            }
	        }
	    }
	    
	    String swap (String s, int a, int b){
	        char[] arr = s.toCharArray();
	        char temp = arr[a];
	        arr[a] = arr[b];
	        arr[b] = temp;
	        return new String(arr);
	    }

}
