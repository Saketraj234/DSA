
/**
 * Problem: 68. Text Justification
 *
 * Given an array of words and maxWidth,
 * format the text so that each line has exactly maxWidth characters.
 *
 * Approach:
 * We use Greedy Approach.
 *
 * 1. First, add as many words as possible in one line.
 * 2. Calculate total characters and available spaces.
 * 3. Distribute spaces equally between words.
 * 4. If spaces cannot be divided equally,
 *    give extra spaces to the left gaps.
 * 5. Last line and single-word lines are left justified.
 *
 * Time Complexity: O(n * maxWidth)
 * Space Complexity: O(maxWidth)
 */

class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {

        List<String> result = new ArrayList<>();

        int i = 0;

        while (i < words.length) {

            int j = i + 1;
            int letters = words[i].length();

            // Find maximum words that can fit in one line
            while (j < words.length &&
                   letters + words[j].length() + (j - i) <= maxWidth) {

                letters += words[j].length();
                j++;
            }

            int gaps = j - i - 1;
            StringBuilder line = new StringBuilder();

            // Last line or single word: Left Justify
            if (j == words.length || gaps == 0) {

                for (int k = i; k < j; k++) {

                    line.append(words[k]);

                    if (k < j - 1) {
                        line.append(" ");
                    }
                }

                // Add remaining spaces at the end
                while (line.length() < maxWidth) {
                    line.append(" ");
                }

            } else {

                // Distribute spaces equally
                int spaces = maxWidth - letters;

                int spacePerGap = spaces / gaps;
                int extraSpaces = spaces % gaps;

                for (int k = i; k < j; k++) {

                    line.append(words[k]);

                    if (k < j - 1) {

                        int count = spacePerGap;

                        // Extra spaces go to left gaps
                        if (k - i < extraSpaces) {
                            count++;
                        }

                        for (int s = 0; s < count; s++) {
                            line.append(" ");
                        }
                    }
                }
            }

            result.add(line.toString());

            i = j;
        }

        return result;
    }
}
