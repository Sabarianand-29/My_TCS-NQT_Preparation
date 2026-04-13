package Strings;

public class lexographic {
	public static void main(String[] args) {
		System.out.println(lexo("abcdxyz"));
		
	}
	
	static String lexo(String s) {
		
		StringBuilder sb = new StringBuilder();
		for(int i=0; i<s.length();i++) {
			char oCh = s.charAt(i);
			int n = s.charAt(i);
			
			if(n==90) {
				sb.append((char)(65));
			}else if(n==122) {
				sb.append((char)97);
			}else if((n >= 65 && n < 90) || (n >= 97 && n < 122)){
				sb.append((char)(n+1));
			}else {
				sb.append(oCh);
			}
		}
		
		return new String(sb);
	}

}
