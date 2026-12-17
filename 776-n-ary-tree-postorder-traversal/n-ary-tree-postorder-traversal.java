class Solution {
    public List<Integer> postorder(Node root) {
        List<Integer> values = new ArrayList<>();
        visit(root, values);
        return values;
    }
    private void visit(Node node, List<Integer> values) {
        if (node == null) return;
        for (Node child : node.children) {
            visit(child, values);
        }
        values.add(node.val);
    }
}