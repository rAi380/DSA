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
    public int maxDepth(TreeNode root){
        if(root==null){
            return 0;
        }
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        return 1 + Math.max(left,right);
    }
    public TreeNode LCA(TreeNode root,TreeNode p,TreeNode q){
        if(root==null){
            return null;
        }
        if(root==p || root==q){
            return root;
        }
        TreeNode left = LCA(root.left,p,q);
        TreeNode right = LCA(root.right,p,q);
        if(left!=null && right!=null){
            return root;
        }else if(left!=null){
            return left;
        }else{
            return right;
        }
    }
    public void leaf(TreeNode root,int curr, int maxi,ArrayList<TreeNode> ans){
        if(root==null){
            return ;
        }
        if(root.left==null && root.right==null){
            if(curr==maxi){
                ans.add(root);
            }
        }
        leaf(root.left,curr+1,maxi,ans);
        leaf(root.right,curr+1,maxi,ans);
    }
    public TreeNode lcaDeepestLeaves(TreeNode root) {
        int maxi = maxDepth(root);
        ArrayList<TreeNode> ans = new ArrayList<>();
        leaf(root,1,maxi,ans);
        TreeNode p = ans.get(0);
        for(int i=1;i<ans.size();i++){
            p = LCA(root,p,ans.get(i));
        }
        return p;
    }
}