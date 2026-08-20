class Solution {
    public List<String> binaryTreePaths(TreeNode root) {

        List<String> path = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        if (root == null) {
            return path;
        }

        findPaths(root, sb, path);

        return path;
    }

    void findPaths(TreeNode root, StringBuilder sb, List<String> path) {

        if (root == null) {
            return;
        }

        int len = sb.length();

        sb.append(root.val);

        if (root.left == null && root.right == null) {
            path.add(sb.toString());
        } else {

            sb.append("->");

            findPaths(root.left, sb, path);
            findPaths(root.right, sb, path);
        }

        sb.setLength(len);
    }
}