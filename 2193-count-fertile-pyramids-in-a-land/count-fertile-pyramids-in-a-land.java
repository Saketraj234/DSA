/**
 * Problem: 2088. Count Fertile Pyramids in a Land
 *
 * Given a 0/1 grid, count all possible fertile pyramids.
 * A fertile pyramid contains only 1s.
 *
 * Approach:
 * We use Dynamic Programming (DP).
 *
 * A pyramid can point in two directions:
 * 1. Downward Pyramid
 * 2. Upward Pyramid
 *
 * For Downward Pyramid:
 * dp[i][j] = Math.min(
 *     dp[i + 1][j - 1],
 *     dp[i + 1][j],
 *     dp[i + 1][j + 1]
 * ) + 1
 *
 * For Upward Pyramid:
 * dp[i][j] = Math.min(
 *     dp[i - 1][j - 1],
 *     dp[i - 1][j],
 *     dp[i - 1][j + 1]
 * ) + 1
 *
 * If grid[i][j] == 1:
 * We calculate the maximum pyramid height.
 *
 * Each cell contributes (dp[i][j] - 1) pyramids.
 *
 * Final Answer = Downward Count + Upward Count
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n)
 */

class Solution {

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];

        int count = 0;

        // Count Downward Pyramids
        for (int i = m - 1; i >= 0; i--) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    dp[i][j] = 1;

                    if (i + 1 < m && j > 0 && j < n - 1) {

                        dp[i][j] = Math.min(
                            dp[i + 1][j - 1],
                            Math.min(
                                dp[i + 1][j],
                                dp[i + 1][j + 1]
                            )
                        ) + 1;
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        // Reset DP Array
        dp = new int[m][n];

        // Count Upward Pyramids
        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    dp[i][j] = 1;

                    if (i > 0 && j > 0 && j < n - 1) {

                        dp[i][j] = Math.min(
                            dp[i - 1][j - 1],
                            Math.min(
                                dp[i - 1][j],
                                dp[i - 1][j + 1]
                            )
                        ) + 1;
                    }

                    count += dp[i][j] - 1;
                }
            }
        }

        return count;
    }
}