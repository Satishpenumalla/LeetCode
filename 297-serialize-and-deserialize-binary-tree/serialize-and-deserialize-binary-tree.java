public class Codec {
    public String serialize(TreeNode root) {
        StringBuilder data = new StringBuilder();
        write(root, data);
        return data.toString();
    }
    private void write(TreeNode node, StringBuilder data) {
        if (node == null) {
            data.append("#,");
            return;
        }
        data.append(node.val).append(',');
        write(node.left, data);
        write(node.right, data);
    }
    public TreeNode deserialize(String data) {
        return read(new ArrayDeque<>(Arrays.asList(data.split(","))));
    }
    private TreeNode read(Deque<String> values) {
        String value = values.remove();
        if (value.equals("#")) {
            return null;
        }
        TreeNode node = new TreeNode(Integer.parseInt(value));
        node.left = read(values);
        node.right = read(values);
        return node;
    }
}