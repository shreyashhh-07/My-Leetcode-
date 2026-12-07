/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> preorder = new ArrayList<>();
        
          helper(root , preorder);
          return preorder;
    }

    public void helper(TreeNode root , List<Integer> preorder){
          TreeNode node = root;
          if(node==null)return;
        preorder.add(node.val);
        helper(node.left , preorder);
        helper(node.right , preorder );
    }
}