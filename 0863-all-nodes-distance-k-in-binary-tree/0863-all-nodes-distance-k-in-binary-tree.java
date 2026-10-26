/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    static int count = 0;
    public static void dfs(TreeNode root,List<List<Integer>> adj){
        if(root==null){
            return;
        }
        if(root.left!=null){
            adj.get(root.val).add(root.left.val);
            adj.get(root.left.val).add(root.val);
        }
        if(root.right!=null){
            adj.get(root.val).add(root.right.val);
            adj.get(root.right.val).add(root.val);
        }
        dfs(root.left,adj);
        dfs(root.right,adj);

    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<List<Integer>> adj = new ArrayList<>();
        count = 0;
        preorder(root);
        for(int i=0;i<count;i++){
            adj.add(new ArrayList<>());
        }
        dfs(root,adj); 
        Queue<Integer> q = new LinkedList<>();
        q.add(target.val);
        int distance[] = new int[count];
        int level = 0;
        Arrays.fill(distance,-1);
        int visited[] = new int[count];
        distance[target.val] = 0;
        visited[target.val] = 1;
        while(!q.isEmpty()){
            int curr = q.poll();
            for(int nbr : adj.get(curr)){
                if(visited[nbr]==0){
                    visited[nbr] = 1;
                    distance[nbr] = distance[curr] + 1;
                    q.add(nbr);
                }
            }
            

        }
        List<Integer> ans = new ArrayList<>();
        for(int i=0;i<distance.length;i++){
            if(distance[i]==k){
                ans.add(i);
            }
        } 
        return ans;

    }
    public static void preorder(TreeNode root){
        if(root==null){
            return;
        }
        count = Math.max(count, root.val + 1);
        preorder(root.left);
        preorder(root.right);
    }
}