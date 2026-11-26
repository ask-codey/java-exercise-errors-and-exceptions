/*
 * Part 2: logic errors.
 *
 * Every method in this file compiles and runs, and every one gives a wrong answer for some orders. Work out the right
 * answer by hand, find the first wrong value with print statements or the debugger, and fix the line that made it.
 * The comment above each method says what it should return.
 */
public class Kitchen {

    /*
     * Return how many pizzas to make for a party. A pizza has 8 slices, every guest eats 3 slices, and a party that
     * doesn't finish its last pizza still gets it.
     *
     * pizzasFor(8) -> 3   (24 slices: exactly 3 pizzas)
     * pizzasFor(5) -> 2   (15 slices: 1 pizza has 8, so a second one is needed)
     * pizzasFor(0) -> 0
     */
    public static int pizzasFor(int guests) {
        return guests * 3 / 8;
    }

    /*
     * Return the average of the star ratings, with its decimals. The array always has at least one rating.
     *
     * averageRating(new int[] {4, 5, 5}) -> 4.666666666666667
     * averageRating(new int[] {3, 4})    -> 3.5
     */
    public static double averageRating(int[] ratings) {
        int sum = 0;
        for (int rating : ratings) {
            sum += rating;
        }
        return sum / ratings.length;
    }

    /*
     * Return whether the shop is open at an hour of the day, from 0 to 23. It opens at 11 and closes at 22, so it is
     * open at hour 11 and closed at hour 22.
     *
     * isOpen(11) -> true
     * isOpen(21) -> true
     * isOpen(22) -> false
     * isOpen(9)  -> false
     */
    public static boolean isOpen(int hour) {
        return hour >= 11 && hour <= 22;
    }

    /*
     * Return the largest order of the day, in pizzas. The array always has at least one order.
     *
     * largestOrder(new int[] {2, 7, 3}) -> 7
     * largestOrder(new int[] {2, 3, 9}) -> 9
     */
    public static int largestOrder(int[] orders) {
        int largest = orders[0];
        for (int i = 1; i < orders.length - 1; i++) {
            if (orders[i] > largest) {
                largest = orders[i];
            }
        }
        return largest;
    }
}
