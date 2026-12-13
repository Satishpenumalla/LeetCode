class Solution {
    public int maxPathSum(TreeNode root) {
        int[] best = {Integer.MIN_VALUE};
        gain(root, best);
        return best[0];
    }
    private int gain(TreeNode node, int[] best) {
        if (node == null) {
            return 0;
        }
        int left = Math.max(0, gain(node.left, best));
        int right = Math.max(0, gain(node.right, best));
        best[0] = Math.max(best[0], left + right + node.val);
        return node.val + Math.max(left, right);
    }
}