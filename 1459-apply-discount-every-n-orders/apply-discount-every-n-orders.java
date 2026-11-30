/**
 * Problem: 1357. Apply Discount Every n Orders
 *
 * Design a Cashier class that applies a discount
 * to every nth customer's bill.
 *
 * Approach:
 * We use HashMap to store product prices.
 *
 * product[i] -> prices[i]
 *
 * In getBill():
 * 1. Increment customer count.
 * 2. Calculate total bill using HashMap.
 * 3. If count % n == 0, apply discount.
 *
 * Discount Formula:
 * total = total - (total * discount / 100.0)
 *
 * Time Complexity: O(m) per getBill() call
 * Space Complexity: O(p)
 */

class Cashier {

    int n;
    int discount;
    int count = 0;
    HashMap<Integer, Integer> map = new HashMap<>();

    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n = n;
        this.discount = discount;

        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        count++;

        double total = 0;

        for (int i = 0; i < product.length; i++) {
            total += map.get(product[i]) * amount[i];
        }

        if (count % n == 0) {
            total = total - (total * discount / 100.0);
        }

        return total;
    }
}
