class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String, Double>> graph = new HashMap<>();
        for (int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);
            graph.computeIfAbsent(a, key -> new HashMap<>()).put(b, values[i]);
            graph.computeIfAbsent(b, key -> new HashMap<>()).put(a, 1.0 / values[i]);
        }
        double[] answer = new double[queries.size()];
        for (int i = 0; i < queries.size(); i++) {
            List<String> query = queries.get(i);
            answer[i] = ratio(graph, query.get(0), query.get(1), new HashSet<>());
        }
        return answer;
    }
    private double ratio(Map<String, Map<String, Double>> graph, String a, String b, Set<String> seen) {
        if (!graph.containsKey(a) || !seen.add(a)) {
            return -1;
        }
        if (a.equals(b)) {
            return 1;
        }
        for (var edge : graph.get(a).entrySet()) {
            double rest = ratio(graph, edge.getKey(), b, seen);
            if (rest > 0) {
                return edge.getValue() * rest;
            }
        }
        return -1;
    }
}