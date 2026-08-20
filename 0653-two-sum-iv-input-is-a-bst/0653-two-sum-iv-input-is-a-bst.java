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
    public boolean findTarget(TreeNode root, int k) {
        ArrayList<Integer> arr = new ArrayList<>();
        inorder(root,arr);
        int l = 0;
        int r = arr.size()-1;
        while(l<r){
            if((arr.get(l) + arr.get(r))==k){
                return true;
            }else if((arr.get(l) + arr.get(r)) < k){
                l++;
            }else{
                r--;
            }
        }
        return false;
    }
    public static ArrayList<Integer> inorder(TreeNode root, ArrayList<Integer> arr){
        if(root==null){
            return arr;
        }
        inorder(root.left,arr);
        arr.add(root.val);
        inorder(root.right,arr);
        return arr;
    }
}