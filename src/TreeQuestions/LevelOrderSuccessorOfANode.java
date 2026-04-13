package TreeQuestions;

import java.util.*;

public class LevelOrderSuccessorOfANode {
	public static void main(String[] args) {
		
	}
	
	static int fn(TreeNode root, int value) {
		if(root==null) {
			return 0;
		}
		
		Queue<TreeNode> q = new LinkedList<>();
		q.offer(root);
		int ans =0;
		
		while(!q.isEmpty()) {
			TreeNode node = q.poll();
			if(node.left!=null) {
				q.add(node.left);
			}
			
			if(node.right!=null) {
				q.add(node.right);
			}
			
			if(node.val==value) {
				ans = q.peek().val;
				break;
			}
		}
		
		return ans;
		
	}

}

class TreeNode{
	int val;
	TreeNode left;
	TreeNode right;
	
	TreeNode(){
		
	}
	
	TreeNode(int val){
		this.val = val;
	}
	
	TreeNode(int val, TreeNode left, TreeNode right){
		this.val = val;
		this.left = left;
		this.right = right;
	}
}
