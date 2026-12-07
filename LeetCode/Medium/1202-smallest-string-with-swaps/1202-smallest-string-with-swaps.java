import java.util.*;

class Solution {

    int[] parent;

    // Find operation
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Union operation
    public void union(int a, int b) {

        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent[rootA] = rootB;
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        parent = new int[n];

        // Initialize parent array
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Connect indices
        for (List<Integer> pair : pairs) {

            int a = pair.get(0);
            int b = pair.get(1);

            union(a, b);
        }

        // Group characters based on connected components
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            map.putIfAbsent(root, new PriorityQueue<>());

            map.get(root).offer(s.charAt(i));
        }

        // Construct the smallest string
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {

            int root = find(i);

            result.append(map.get(root).poll());
        }

        return result.toString();
    }
}