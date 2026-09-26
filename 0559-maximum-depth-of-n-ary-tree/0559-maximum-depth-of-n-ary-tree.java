/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public static int bfs(Node root){
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        int len = 0;
        while(!q.isEmpty()){
            int size = q.size();
            for(int i=1;i<=size;i++){
                Node node = q.poll();
                for(Node child : node.children){
                    q.add(child);
                }
            }
            len++;
        }
        return len;
    }
    public int maxDepth(Node root) {
        if(root==null){
            return 0;
        }
        return bfs(root);
    }
}