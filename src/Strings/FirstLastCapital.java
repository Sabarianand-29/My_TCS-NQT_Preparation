package Strings;

public class FirstLastCapital {
	public static void main(String[] args) {
		System.out.println(FLCap("I am a boy"));
		
	}
	
	static String FLCap(String s) {
		int i=0;
		StringBuilder sb = new StringBuilder();
		
		while(i<s.length()) {
			if((i==0 || i==s.length()-1) && (Character.isAlphabetic(s.charAt(i)))) {
				sb.append(Character.toUpperCase(s.charAt(i++)));
				
			}else if(i<s.length() && Character.isAlphabetic(s.charAt(i)) && (((i+1)<s.length()) && s.charAt(i+1)==' ')) {
				sb.append(Character.toUpperCase(s.charAt(i))).append(s.charAt(++i));
				i++;
			}else if(i<s.length() && Character.isAlphabetic(s.charAt(i)) && (((i-1)>=0) && s.charAt(i-1)==' ')) {
				sb.append(Character.toUpperCase(s.charAt(i)));
				i++;
			}else if(i==s.length()-1) {
				sb.append(Character.toUpperCase(s.charAt(i)));
				break;
			}
			else if(i<s.length()) {
				sb.append(s.charAt(i));
				i++;
			}
			
			
		}
		return new String(sb);
	}

}
