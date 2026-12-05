/**
 * Problem: 3561. Resulting String After Adjacent Removals
 *
 * Approach:
 * We use a Character Array as a Stack.
 *
 * Traverse the string from left to right.
 *
 * If the current character and stack top are consecutive,
 * remove the stack top using top--.
 *
 * Otherwise, push the current character into the stack.
 *
 * Consecutive condition:
 * diff == 1 || diff == 25
 *
 * Finally, return the remaining characters.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public String resultingString(String s) {

        char[] stack = new char[s.length()];
        int top = 0;

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            if (top > 0) {

                int diff = Math.abs(stack[top - 1] - c);

                if (diff == 1 || diff == 25) {
                    top--;
                    continue;
                }
            }

            stack[top++] = c;
        }

        return new String(stack, 0, top);
    }
}