class Solution {
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        collect(root1, a);
        collect(root2, b);
        return a.equals(b);
    }
    private void collect(TreeNode node, List<Integer> leaves) {
        if (node == null) return;
        if (node.left == null && node.right == null) {
            leaves.add(node.val);
            return;
        }
        collect(node.left, leaves);
        collect(node.right, leaves);
    }
}