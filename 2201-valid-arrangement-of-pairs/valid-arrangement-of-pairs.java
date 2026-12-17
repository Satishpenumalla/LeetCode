import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            outDegree.put(u, outDegree.getOrDefault(u, 0) + 1);
            inDegree.put(v, inDegree.getOrDefault(v, 0) + 1);
        }

        // Find Eulerian path start node: outDegree - inDegree == 1 if one exists
        int start = pairs[0][0];
        for (int node : outDegree.keySet()) {
            int out = outDegree.getOrDefault(node, 0);
            int in = inDegree.getOrDefault(node, 0);
            if (out - in == 1) {
                start = node;
                break;
            }
        }

        // Hierholzer's algorithm via explicit stack to avoid recursion depth issues
        List<Integer> nodePath = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.removeFirst());
            } else {
                nodePath.add(stack.pop());
            }
        }

        Collections.reverse(nodePath);

        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < nodePath.size() - 1; i++) {
            result[i][0] = nodePath.get(i);
            result[i][1] = nodePath.get(i + 1);
        }

        return result;
    }
}