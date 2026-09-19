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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        solve(root,targetSum,ans,arr);
        return ans;

    }
    public static void solve(TreeNode root,int targetSum,List<List<Integer>> ans,List<Integer> arr){
        
        if(root==null){
            return;
        }
        if(root.val==targetSum && root.left==null && root.right==null){
            arr.add(root.val);
            ans.add(new ArrayList<>(arr));
        }else{
            arr.add(root.val);
            solve(root.left,targetSum-root.val,ans,arr);
            solve(root.right,targetSum-root.val,ans,arr);
        }
        
        arr.remove(arr.size()-1);
    }
}