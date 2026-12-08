/**
 * Problem: 2256. Minimum Average Difference
 *
 * Given an integer array nums.
 * Find the index where the absolute difference between
 * the average of the left and right parts is minimum.
 *
 * Approach:
 * We use Prefix Sum.
 *
 * First calculate the total sum of the array.
 *
 * For every index i:
 * leftAvg = prefixSum / (i + 1)
 * rightAvg = (totalSum - prefixSum) / (n - i - 1)
 *
 * If the right part is empty, rightAvg = 0.
 *
 * Calculate the absolute difference between both averages.
 *
 * Update the minimum difference and its index.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long totalSum = 0;

        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDiff = Long.MAX_VALUE;

        int result = 0;

        for (int i = 0; i < n; i++) {

            prefixSum += nums[i];

            long leftAvg = prefixSum / (i + 1);

            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = (totalSum - prefixSum) / (n - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < minDiff) {
                minDiff = diff;
                result = i;
            }
        }

        return result;
    }
}
