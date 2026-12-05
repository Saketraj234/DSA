/**
 * Problem: 3561. Resulting String After Adjacent Removals
 *
 * Given a string s consisting of lowercase English letters,
 * repeatedly remove the leftmost adjacent pair of characters
 * that are consecutive in the alphabet.
 *
 * Note: 'a' and 'z' are also considered consecutive.
 *
 * Approach:
 * We use Stack (StringBuilder).
 *
 * Traverse the string character by character.
 *
 * If the last character in the stack and current character
 * are consecutive, remove the last character.
 *
 * Otherwise, add the current character to the stack.
 *
 * Consecutive condition:
 * Math.abs(a - b) == 1 || Math.abs(a - b) == 25
 *
 * Finally, return the remaining string.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

class Solution {
    public String resultingString(String s) {

        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {

            if (stack.length() > 0 &&
                (Math.abs(stack.charAt(stack.length() - 1) - c) == 1 ||
                 Math.abs(stack.charAt(stack.length() - 1) - c) == 25)) {

                stack.deleteCharAt(stack.length() - 1);

            } else {
                stack.append(c);
            }
        }

        return stack.toString();
    }
}