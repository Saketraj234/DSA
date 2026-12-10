/**
 * Problem: 2295. Replace Elements in an Array
 *
 * Given a 0-indexed array nums and a 2D array operations,
 * perform operations where operations[i] = [oldValue, newValue].
 *
 * Replace every occurrence of oldValue with newValue.
 * Return the modified array.
 *
 * Approach:
 * We use HashMap to store element and its index.
 *
 * First, store each number with its index in the map.
 *
 * For every operation:
 * 1. Find the index of oldValue.
 * 2. Replace nums[index] with newValue.
 * 3. Update the map by removing oldValue
 *    and adding newValue with the same index.
 *
 * Time Complexity: O(n + m)
 * Space Complexity: O(n)
 */

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] op : operations) {

            int oldValue = op[0];
            int newValue = op[1];

            int index = map.get(oldValue);

            nums[index] = newValue;

            map.remove(oldValue);
            map.put(newValue, index);
        }

        return nums;
    }
}