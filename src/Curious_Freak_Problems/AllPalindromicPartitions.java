package Curious_Freak_Problems;

// https://www.geeksforgeeks.org/problems/find-all-possible-palindromic-partitions-of-a-string/1?page=2&category=Backtracking&sortBy=submissions

import java.util.*;

public class AllPalindromicPartitions {
	public ArrayList<ArrayList<String>> palinParts(String s) {
        ArrayList<ArrayList<String>> result = new ArrayList<>();
        ArrayList<String> path = new ArrayList<>();
        helper(0, s , path, result);
        return result;
        
    }

    void helper(int index, String s, ArrayList<String> path, ArrayList<ArrayList<String>> result){
        if(index==s.length()){
            result.add(new ArrayList<>(path));
            return;
        }

        for(int i=index; i<s.length(); i++){
            if(palindrome(s, index, i)){
                path.add(s.substring(index, i+1));
                helper(i+1, s, path, result);
                path.remove(path.size()-1);
            }
        }
    }

    boolean palindrome(String s, int start, int end){
        while(start<=end){
            if(s.charAt(start++)!=s.charAt(end--)){
                return false;
            }
        }

        return true;
    }

}
