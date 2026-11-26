/*
 * Part 1: compile errors.
 *
 * This file doesn't compile yet: it has three compile errors, one in each method. Until they're fixed, nothing in the
 * project can run, not even the tests. Read the first message javac (or Maven) gives you, fix it, and compile again.
 * The comment above each method says what it should do once it compiles.
 */
public class Receipt {

    /*
     * Return the price of one line of an order: the quantity times the price of one pizza.
     *
     * lineTotal(3, 12.50) -> 37.5
     * lineTotal(1, 9.50)  -> 9.5
     */
    public static double lineTotal(int quantity, double price) {
        double total = quantity * prise;
        return total;
    }

    /*
     * Return one line of a receipt: the quantity, " x ", the name, ": $", then the line total with two decimals.
     *
     * receiptLine("Margherita", 3, 12.50) -> "3 x Margherita: $37.50"
     * receiptLine("Veggie", 1, 11.00)     -> "1 x Veggie: $11.00"
     */
    public static String receiptLine(String name, int quantity, double price) {
        return quantity + " x " + name + ": $" + String.format("%.2f", lineTotal(quantity, price))
    }

    /*
     * Return the quantity a customer typed, as a whole number. (Part 3 deals with text that isn't a number.)
     *
     * quantityFrom("3")  -> 3
     * quantityFrom("12") -> 12
     */
    public static int quantityFrom(String typed) {
        int quantity = typed;
        return quantity;
    }
}
