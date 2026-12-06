/**
 * Problem: 2097. Valid Arrangement of Pairs
 *
 * Approach:
 * We use Graph Theory and Eulerian Path.
 *
 * 1. Create a directed graph using HashMap.
 * 2. Calculate In-Degree and Out-Degree of every node.
 * 3. Find the starting node:
 *    - If out-degree - in-degree = 1, start from that node.
 *    - Otherwise, start from the first pair's source.
 * 4. Apply Hierholzer's Algorithm using DFS.
 * 5. Reverse the path and construct the answer.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

class Solution {
    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {

            int u = p[0];
            int v = p[1];

            graph.computeIfAbsent(u, x -> new ArrayDeque<>()).add(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        Stack<Integer> stack = new Stack<>();
        List<Integer> path = new ArrayList<>();

        stack.push(start);

        while (!stack.isEmpty()) {

            int node = stack.peek();

            if (graph.containsKey(node) && !graph.get(node).isEmpty()) {

                stack.push(graph.get(node).poll());

            } else {

                path.add(stack.pop());
            }
        }

        Collections.reverse(path);

        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}