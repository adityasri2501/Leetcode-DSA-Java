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

        // Find starting node where outDegree - inDegree == 1 (Eulerian path start)
        int start = pairs[0][0];
        for (int node : outDegree.keySet()) {
            int out = outDegree.getOrDefault(node, 0);
            int in = inDegree.getOrDefault(node, 0);
            if (out - in == 1) {
                start = node;
                break;
            }
        }

        List<int[]> path = new ArrayList<>();
        dfs(start, adj, path);

        Collections.reverse(path);
        return path.toArray(new int[pairs.length][2]);
    }

    private void dfs(int curr, Map<Integer, Deque<Integer>> adj, List<int[]> path) {
        Deque<Integer> neighbors = adj.get(curr);
        while (neighbors != null && !neighbors.isEmpty()) {
            int next = neighbors.removeFirst();
            dfs(next, adj, path);
            path.add(new int[]{curr, next});
        }
    }
}