/**
 * Problem: 1203. Sort Items by Groups Respecting Dependencies
 *
 * Given n items and m groups, each item belongs to a group.
 * Some items have dependencies.
 * Return an ordering that satisfies all dependencies
 * and keeps items of the same group together.
 *
 * Approach:
 * We use Topological Sorting (Kahn's Algorithm).
 *
 * 1. Assign a unique group to every item having group[i] = -1.
 *
 * 2. Create two graphs:
 *    - Item Graph: Stores item dependencies.
 *    - Group Graph: Stores dependencies between groups.
 *
 * 3. Calculate indegree for both graphs.
 *
 * 4. Apply BFS Topological Sort on the Group Graph.
 *
 * 5. For every group, apply Topological Sort
 *    on its items using the Item Graph.
 *
 * 6. Combine all sorted items group by group.
 *
 * If any cycle exists, return an empty array.
 *
 * Time Complexity: O(n + m + E)
 * Space Complexity: O(n + m + E)
 */

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Build both graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort of groups
        List<Integer> sortedGroups =
            topoSort(groupGraph, groupIndegree);

        if (sortedGroups.size() != m) {
            return new int[0];
        }

        // Store items belonging to each group
        List<List<Integer>> groups = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groups.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            groups.get(group[i]).add(i);
        }

        int[] ans = new int[n];
        int index = 0;

        // Sort items inside each group
        for (int g : sortedGroups) {

            List<Integer> items = groups.get(g);

            if (items.isEmpty()) {
                continue;
            }

            // Build subgraph for current group
            Map<Integer, Integer> indegree = new HashMap<>();

            for (int item : items) {
                indegree.put(item, 0);
            }

            for (int item : items) {
                for (int next : itemGraph.get(item)) {

                    if (group[next] == g) {
                        indegree.put(next,
                            indegree.get(next) + 1);
                    }
                }
            }

            Queue<Integer> q = new LinkedList<>();

            for (int item : items) {
                if (indegree.get(item) == 0) {
                    q.offer(item);
                }
            }

            int count = 0;

            while (!q.isEmpty()) {

                int curr = q.poll();

                ans[index++] = curr;
                count++;

                for (int next : itemGraph.get(curr)) {

                    if (group[next] == g) {

                        indegree.put(next,
                            indegree.get(next) - 1);

                        if (indegree.get(next) == 0) {
                            q.offer(next);
                        }
                    }
                }
            }

            // Cycle detected inside group
            if (count != items.size()) {
                return new int[0];
            }
        }

        return ans;
    }

    // Kahn's Topological Sort
    private List<Integer> topoSort(
        List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> q = new LinkedList<>();
        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) {

            int curr = q.poll();
            result.add(curr);

            for (int next : graph.get(curr)) {

                indegree[next]--;

                if (indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return result;
    }
}