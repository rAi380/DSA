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
    static int target;
    public boolean hasPathSum(TreeNode root, int targetSum) {
        // if(root==null){
        //     return false;
        // }
        // int sum = 0;
        // if(root.left==null && root.right==null){
        //     return targetSum==root.val;
        // }
        
        // return hasPathSum(root.left,targetSum-root.val) || hasPathSum(root.right,targetSum-root.val);
        target = targetSum;
        return helper(root,0);
    }

    public static boolean helper(TreeNode root, int sum){
        if(root==null){
            return false;
        }
        sum+=root.val;
        if(root.left==null && root.right==null){
            return sum == target;
        }

        boolean l = helper(root.left,sum);
        boolean r = helper(root.right,sum);

        return l || r;
    }
}