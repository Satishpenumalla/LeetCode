class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> visible = new ArrayList<>();
        visit(root, 0, visible);
        return visible;
    }
    private void visit(TreeNode node, int depth, List<Integer> visible) {
        if (node == null) {
            return;
        }
        if (depth == visible.size()) {
            visible.add(node.val);
        }
        visit(node.right, depth + 1, visible);
        visit(node.left, depth + 1, visible);
    }
}