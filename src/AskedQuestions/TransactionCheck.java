package AskedQuestions;

import java.util.*;

public class TransactionCheck {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int n = in.nextInt();
		int prevtime =  -1;
		Set<String> set = new HashSet<>();
		System.out.println(set.size());
		
		for(int i=1; i<=n; i++) {
			String sender = in.next();
			String receiver = in.next();
			int timestamp = in.nextInt();
			int amount = in.nextInt();
			
			if(set.contains(sender+"-"+receiver)) {
				System.out.println("Duplicate");
				return;
			}
			
			set.add(sender+"-"+receiver);
			
			if(prevtime!=-1 && (timestamp-prevtime)>60) {
				System.out.println("Fraud Detected");
				return;
			}
			
			prevtime = timestamp;
		}
		
		System.out.println("All transactions are valid");
	}

}
