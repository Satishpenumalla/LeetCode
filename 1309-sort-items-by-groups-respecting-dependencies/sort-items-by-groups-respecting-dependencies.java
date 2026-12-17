import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign a unique virtual group ID to ungrouped items (group[i] == -1)
        int nextGroupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = nextGroupId++;
            }
        }

        int totalGroups = nextGroupId;

        // Group graph: edges group[u] -> group[v] when item u must come before item v
        List<List<Integer>> groupGraph = new ArrayList<>(totalGroups);
        for (int g = 0; g < totalGroups; g++) {
            groupGraph.add(new ArrayList<>());
        }
        int[] groupIndegree = new int[totalGroups];

        // Item graph: edges u -> v when item u must come before item v
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }
        int[] itemIndegree = new int[n];

        for (int v = 0; v < n; v++) {
            int groupV = group[v];
            for (int u : beforeItems.get(v)) {
                itemGraph.get(u).add(v);
                itemIndegree[v]++;

                int groupU = group[u];
                if (groupU != groupV) {
                    groupGraph.get(groupU).add(groupV);
                    groupIndegree[groupV]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, totalGroups);
        if (groupOrder.size() != totalGroups) {
            return new int[0];
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Bucket items in valid topological order by their group
        Map<Integer, List<Integer>> itemsByGroup = new HashMap<>();
        for (int item : itemOrder) {
            itemsByGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        // Assemble final answer following the topological order of groups
        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> itemsInGroup = itemsByGroup.get(g);
            if (itemsInGroup != null) {
                for (int item : itemsInGroup) {
                    result[idx++] = item;
                }
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int size) {
        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>(size);
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);
            for (int next : graph.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order;
    }
}