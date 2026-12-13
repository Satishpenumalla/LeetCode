class Solution {
    public void reorderList(ListNode head) {
        Deque<ListNode> nodes = new ArrayDeque<>();
        for (ListNode node = head; node != null; node = node.next) {
            nodes.addLast(node);
        }
        ListNode tail = nodes.removeFirst();
        while (!nodes.isEmpty()) {
            tail.next = nodes.removeLast();
            tail = tail.next;
            if (!nodes.isEmpty()) {
                tail.next = nodes.removeFirst();
                tail = tail.next;
            }
        }
        tail.next = null;
    }
}