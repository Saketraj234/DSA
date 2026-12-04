/**
 * Problem: 3884. First Matching Character From Both Ends
 *
 * Given a string s of length n.
 * Return the smallest index i where:
 * s[i] == s[n - i - 1].
 *
 * Approach:
 * We use Two Pointers.
 *
 * Compare characters from both ends.
 *
 * If both characters are equal, return the index.
 *
 * Move left forward and right backward.
 *
 * If no matching character is found, return -1.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

class Solution {
    public int firstMatchingIndex(String s) {

        int n = s.length();

        int left = 0;
        int right = n - 1;

        while (left <= right) {

            if (s.charAt(left) == s.charAt(right)) {
                return left;
            }

            left++;
            right--;
        }

        return -1;
    }
}