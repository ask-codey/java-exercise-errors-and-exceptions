/*
 * Part 4: throwing exceptions.
 *
 * These methods refuse an order that makes no sense by throwing an IllegalArgumentException with a message that says
 * what's wrong, and the last one turns those refusals into words for the screen. The comment above each method says
 * exactly what it should return or throw.
 */
public class OrderRules {

    /*
     * Return the quantity when it is from 1 to 20, both included. Otherwise throw an IllegalArgumentException with the
     * message "Quantity must be 1 to 20, not " and the quantity.
     *
     * checkQuantity(3)  -> 3
     * checkQuantity(20) -> 20
     * checkQuantity(25) -> throws IllegalArgumentException: "Quantity must be 1 to 20, not 25"
     * checkQuantity(0)  -> throws IllegalArgumentException: "Quantity must be 1 to 20, not 0"
     */
    public static int checkQuantity(int quantity) {
        return quantity;
    }

    /*
     * Return the price of one pizza of a size: "small" is 9.50, "medium" is 12.00 and "large" is 15.00. For any other
     * size, throw an IllegalArgumentException with the message "Unknown size: " and the size.
     *
     * pizzaPrice("large") -> 15.0
     * pizzaPrice("small") -> 9.5
     * pizzaPrice("huge")  -> throws IllegalArgumentException: "Unknown size: huge"
     */
    public static double pizzaPrice(String size) {
        return 0;
    }

    /*
     * Return the line the kiosk shows for an order: the quantity, a space, the size, ": $", then the quantity times
     * the price with two decimals. Read the quantity with Integer.parseInt, check it with checkQuantity, and price it
     * with pizzaPrice. Never throw: return "Order refused: " and a message instead.
     *
     *   - When the quantity text can't be read, the message is "Quantity must be a whole number, not " and the text.
     *   - When checkQuantity or pizzaPrice throws, the message is that exception's message.
     *
     * orderSummary("large", "3")   -> "3 large: $45.00"
     * orderSummary("large", "two") -> "Order refused: Quantity must be a whole number, not two"
     * orderSummary("large", "25")  -> "Order refused: Quantity must be 1 to 20, not 25"
     * orderSummary("huge", "2")    -> "Order refused: Unknown size: huge"
     *
     * Watch the order of your catch blocks: a NumberFormatException is a kind of IllegalArgumentException.
     */
    public static String orderSummary(String size, String quantityText) {
        return "";
    }
}
