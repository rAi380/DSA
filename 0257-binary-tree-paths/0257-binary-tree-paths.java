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
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> path = new ArrayList<>();
        StringBuilder sb = new StringBuilder("");
        solve(root,path,sb);
        return path;
    }
    public static void solve(TreeNode root, List<String> path, StringBuilder sb){
        if(root==null){
            return;
        }
        int len = sb.length();
        if(sb.length()!=0){
            sb.append("->");
        }
        
        sb.append(root.val);
        if(root.left==null && root.right==null){
            path.add(sb.toString());
        }else{
            solve(root.left,path,sb);
            solve(root.right,path,sb);
        }
        sb.setLength(len);
        

    }
}