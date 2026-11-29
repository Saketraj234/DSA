/**
 * Problem: 2076. Process Restricted Friend Requests
 *
 * Given n people, restrictions and friend requests.
 * We need to process each request and determine whether
 * two people can become friends without violating restrictions.
 *
 * Approach:
 * We use Disjoint Set Union (DSU).
 *
 * - Find the parent of both requested people.
 * - If both have the same parent, accept the request.
 * - Otherwise, check all restrictions.
 * - If merging them violates any restriction, reject it.
 * - Otherwise, union both groups and accept the request.
 *
 * Final Answer:
 * Return the boolean array containing accepted/rejected requests.
 *
 * Time Complexity: O(m * r * α(n))
 * Space Complexity: O(n + m)
 */

class Solution {

    int[] parent;
    int[] rank;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int x, int y) {

        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (rank[px] < rank[py]) {
            parent[px] = py;
        }
        else if (rank[px] > rank[py]) {
            parent[py] = px;
        }
        else {
            parent[py] = px;
            rank[px]++;
        }
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            boolean valid = true;

            // Check all restrictions
            for (int[] r : restrictions) {

                int a = find(r[0]);
                int b = find(r[1]);

                // Check whether merging violates restriction
                if ((pu == a && pv == b) ||
                    (pu == b && pv == a)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(u, v);
                ans[i] = true;
            }
            else {
                ans[i] = false;
            }
        }

        return ans;
    }
}