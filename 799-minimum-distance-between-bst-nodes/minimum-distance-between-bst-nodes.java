class Solution {
    public int minDiffInBST(TreeNode root) {
        visit(root);
        return best;
    }
    private Integer previous;
    private int best = Integer.MAX_VALUE;
    private void visit(TreeNode node) {
        if (node == null) return;
        visit(node.left);
        if (previous != null) best = Math.min(best, node.val - previous);
        previous = node.val;
        visit(node.right);
    }
}