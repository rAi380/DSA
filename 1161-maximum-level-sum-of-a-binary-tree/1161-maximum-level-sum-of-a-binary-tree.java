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
    public int maxLevelSum(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        if(root==null){
            return 0;
        }
        q.add(root);
        int arr[] = {Integer.MIN_VALUE,0};
        int count = 0;
        while(!q.isEmpty()){
            int size = q.size();
            int sum = 0;
            count++;
            for(int i=0;i<size;i++){
                TreeNode node = q.poll();
                sum+=node.val;
                if(node.left!=null){
                    q.add(node.left);
                }
                if(node.right!=null){
                    q.add(node.right);
                }
            }
            if(sum>arr[0]){
                arr[0] = sum;
                arr[1] = count;
            }

            
        }
        return arr[1];
    }
}