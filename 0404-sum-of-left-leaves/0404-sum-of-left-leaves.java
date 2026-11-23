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
    public static int dfs(TreeNode root, boolean flag){
        if(root==null){
            return 0;
        }
        if(root.left==null && root.right==null){
            if(flag){
                return root.val;
            }
        }
        int left = dfs(root.left,true);
        int right = dfs(root.right,false);
        return left + right;
    }
    public int sumOfLeftLeaves(TreeNode root) {
       return dfs(root,false);
    }
}