/**
 * Problem: 2301. Match Substring After Replacement
 *
 * Approach:
 * We use a 2D boolean array to store valid mappings.
 *
 * mapping[old][new] = true
 *
 * We check every possible substring of s.
 *
 * For each character:
 * - If characters are equal, continue.
 * - Otherwise, check mapping[subChar][sChar].
 *
 * If all characters match, return true.
 *
 * Time Complexity: O(n * m + k)
 * Space Complexity: O(1)
 */

class Solution {

    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        for (char[] pair : mappings) {
            map[pair[0]][pair[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);

                if (subChar != sChar && !map[subChar][sChar]) {
                    match = false;
                    break;
                }
            }

            if (match) {
                return true;
            }
        }

        return false;
    }
}