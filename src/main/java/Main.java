/*
 * Exercise: Errors and Exceptions
 *
 * A place to try your methods by hand. Run it with:   java src/main/java/Main.java   (or the Run arrow in IntelliJ)
 * Check your work with:                             ./mvnw test
 *
 * Nothing here is tested, so change it as you like: add print lines to trace a value, or call a method with your
 * own values.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println(Receipt.receiptLine("Margherita", 3, 12.50));
        System.out.println("pizzasFor(5): " + Kitchen.pizzasFor(5));
        System.out.println("quantityOrZero(\"3\"): " + SafeOrders.quantityOrZero("3"));
        System.out.println(OrderRules.orderSummary("large", "3"));
    }
}
