package Strings;

public class MaximumWord {
	public static void main(String[] args) {
		System.out.println(max("Google Doc"));
	}
	
	static String max(String a) {
		int i=0, j=0, max_len = 0, max_start =0;
		
		while(j<a.length()) {
			int curr_len =0;
			if(j<a.length() && a.charAt(j)!=' ') {
				j++;
			}else {
				curr_len = j-i;
				if(curr_len > max_len) {
					max_len = curr_len;
					max_start = i;
				}
				j++;
				i=j;
			}
		}
		
		return new String(a.substring(max_start, max_start+ max_len));
	}

}
