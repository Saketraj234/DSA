
 /**
  * Problem: 1201. Ugly Number III
  *
  * An ugly number is a positive integer divisible by
  * a, b, or c.
  *
  * Return the nth ugly number.
  *
  * Approach:
  * We use Binary Search + GCD + LCM.
  *
  * Count numbers divisible by a, b, or c:
  *
  * count = mid/a + mid/b + mid/c
  *         - mid/lcm(a,b)
  *         - mid/lcm(b,c)
  *         - mid/lcm(a,c)
  *         + mid/lcm(a,b,c)
  *
  * We use Inclusion-Exclusion Principle to avoid
  * counting duplicate numbers.
  *
  * Find the smallest number where count >= n.
  *
  * Final Answer = low
  *
  * Time Complexity: O(log(2 * 10^9))
  * Space Complexity: O(1)
  */

class Solution {

    public int nthUglyNumber(int n, int a, int b, int c) {

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);

        long abc = lcm(ab, c);

        long low = 1;
        long high = 2000000000L;

        while (low < high) {

            long mid = low + (high - low) / 2;

            long count = mid / a + mid / b + mid / c
                       - mid / ab - mid / bc - mid / ac
                       + mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long gcd(long a, long b) {

        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }
}
