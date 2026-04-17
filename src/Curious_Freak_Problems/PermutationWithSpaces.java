package Curious_Freak_Problems;

import java.util.*;

// https://www.geeksforgeeks.org/problems/permutation-with-spaces3627/1;

public class PermutationWithSpaces {
	 ArrayList<String> ans = new ArrayList<>();

	    ArrayList<String> permutation(String s) {
	        // Code Here
	        
	        String val = "";
	        val+=s.charAt(0);
	        String in = s.substring(1);
	        
	        helper(val, in);
	        return ans;
	        
	    }
	    
	    void helper(String val, String in){
	        if(in.length()==0){
	            ans.add(val);
	            return;
	        }
	        
	        char c = in.charAt(0);
	        helper(val+" "+c, in.substring(1));
	        helper(val+c, in.substring(1));
	    }

}
