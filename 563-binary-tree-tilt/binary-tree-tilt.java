class Solution {
    public int findTilt(TreeNode root) {
        sum(root);
        return tilt;
    }
    private int tilt = 0;
    private int sum(TreeNode node) {
        if (node == null) return 0;
        int left = sum(node.left);
        int right = sum(node.right);
        tilt += Math.abs(left - right);
        return left + right + node.val;
    }
}