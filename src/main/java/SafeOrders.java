/*
 * Part 3: runtime errors.
 *
 * Every method in this file works for good input and stops with an exception for bad input. Keep each one running:
 * catch the exception with try and catch where you can't check for the problem first, and check with an if where one
 * comparison sees it coming. The comment above each method says which to use.
 */
public class SafeOrders {

    /*
     * Return the quantity a customer typed, or 0 when Integer.parseInt can't read it. Catch the exception.
     *
     * quantityOrZero("3")   -> 3
     * quantityOrZero("two") -> 0
     * quantityOrZero("")    -> 0
     */
    public static int quantityOrZero(String text) {
        return Integer.parseInt(text);
    }

    /*
     * Return the topping with this number, counting from 1, or "none" when the order has no topping with that
     * number. Check the number with an if; don't catch an exception.
     *
     * toppingAt(new String[] {"Mushrooms", "Olives"}, 1) -> "Mushrooms"
     * toppingAt(new String[] {"Mushrooms", "Olives"}, 3) -> "none"
     * toppingAt(new String[] {"Mushrooms", "Olives"}, 0) -> "none"
     */
    public static String toppingAt(String[] toppings, int number) {
        return toppings[number - 1];
    }

    /*
     * Return how many letters are in the name on an order, or 0 when there is no name (name is null). Check for null
     * with an if; don't catch an exception.
     *
     * nameLength("Maria") -> 5
     * nameLength(null)    -> 0
     */
    public static int nameLength(String name) {
        return name.length();
    }

    /*
     * Return the total number of pizzas in a list of typed quantities, counting a quantity that can't be read as 0.
     * (quantityOrZero already does that for one quantity.)
     *
     * totalQuantity(new String[] {"2", "3"})        -> 5
     * totalQuantity(new String[] {"2", "two", "4"}) -> 6
     */
    public static int totalQuantity(String[] typed) {
        int total = 0;
        for (String text : typed) {
            total += Integer.parseInt(text);
        }
        return total;
    }

    /*
     * Return what the kiosk did with one typed quantity: "ordered " and the number when it can be read, or "refused"
     * when it can't, then "; screen cleared" either way. Add the "; screen cleared" in a finally block.
     *
     * tryOrder("3")   -> "ordered 3; screen cleared"
     * tryOrder("two") -> "refused; screen cleared"
     */
    public static String tryOrder(String typed) {
        String log = "";
        int quantity = Integer.parseInt(typed);
        log += "ordered " + quantity;
        return log;
    }
}
