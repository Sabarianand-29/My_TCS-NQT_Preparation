package Numbers;

public class FindingSquare {
	public static void main(String[] args) {
		
	}
	
	static int square(int num, int n) {
		if(n==1 || n==0) return 1;
		int ans =1;
		
		if(n<0) {
			num = 1/num;
			n= -(n+1);
			ans = ans*num;
			
		}
		
		while(n>0) {
			if(n%2==1) {
				ans = ans*num;
				n-=1;
			}else {
				num*=num;
				n=n/2;
			}
		}
		
		return ans;
	}

}
