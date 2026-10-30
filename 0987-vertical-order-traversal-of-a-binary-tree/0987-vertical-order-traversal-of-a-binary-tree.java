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
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root==null){
            return ans;
        }
        TreeMap<Integer,TreeMap<Integer,PriorityQueue<Integer>>> map = new TreeMap<>();
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root,0,0));
        while(!q.isEmpty()){
            Pair curr = q.poll();
            TreeNode node = curr.node;
            int hd = curr.hd;
            int vd = curr.vd;
            if(!map.containsKey(hd)){
                map.put(hd,new TreeMap<>());
            }
            if(!map.get(hd).containsKey(vd)){
                map.get(hd).put(vd,new PriorityQueue<>());
            }
            map.get(hd).get(vd).add(node.val);
            if(node.left!=null){
                q.add(new Pair(node.left,hd - 1, vd+1));
            }
            if(node.right!=null){
                q.add(new Pair(node.right,hd+1,vd+1));
            }
        }
        for(TreeMap<Integer,PriorityQueue<Integer>> vertical : map.values()){
            ArrayList<Integer> arr = new ArrayList<>();
            for(PriorityQueue<Integer> p : vertical.values()){
                while(!p.isEmpty()){
                    arr.add(p.poll());
                }
            }
            ans.add(arr);
        }
        return ans;
    }
}
class Pair{
    TreeNode node;
    int hd;
    int vd;
    public Pair(TreeNode node,int hd,int vd){
        this.node = node;
        this.hd = hd;
        this.vd = vd;
    }
}