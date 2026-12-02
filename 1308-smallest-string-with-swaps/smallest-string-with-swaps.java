
class Solution {

    int[] parent;

    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    void union(int a, int b) {
        int pa = find(a);
        int pb = find(b);

        if (pa != pb) {
            parent[pa] = pb;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();
        parent = new int[n];

        // Initialize DSU
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Group characters by connected component
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);

            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }

        // Build smallest string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);
            result.append(map.get(root).poll());
        }

        return result.toString();
    }
}
