import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Part 3: each method keeps running with bad input instead of stopping with an exception. */
class SafeOrdersTests {

    @Test
    @DisplayName("Part 3: quantityOrZero(\"3\") is 3")
    void quantityThree() {
        assertEquals(3, SafeOrders.quantityOrZero("3"));
    }

    @Test
    @DisplayName("Part 3: quantityOrZero(\"two\") can't be read: 0")
    void quantityWord() {
        assertEquals(0, SafeOrders.quantityOrZero("two"));
    }

    @Test
    @DisplayName("Part 3: quantityOrZero(\"\") can't be read: 0")
    void quantityEmpty() {
        assertEquals(0, SafeOrders.quantityOrZero(""));
    }

    @Test
    @DisplayName("Part 3: topping 1 of Mushrooms and Olives is \"Mushrooms\"")
    void toppingOne() {
        assertEquals("Mushrooms", SafeOrders.toppingAt(new String[] {"Mushrooms", "Olives"}, 1));
    }

    @Test
    @DisplayName("Part 3: topping 2 of Mushrooms and Olives is \"Olives\"")
    void toppingTwo() {
        assertEquals("Olives", SafeOrders.toppingAt(new String[] {"Mushrooms", "Olives"}, 2));
    }

    @Test
    @DisplayName("Part 3: topping 3 of Mushrooms and Olives is \"none\"")
    void toppingThree() {
        assertEquals("none", SafeOrders.toppingAt(new String[] {"Mushrooms", "Olives"}, 3));
    }

    @Test
    @DisplayName("Part 3: topping 0 of Mushrooms and Olives is \"none\"")
    void toppingZero() {
        assertEquals("none", SafeOrders.toppingAt(new String[] {"Mushrooms", "Olives"}, 0));
    }

    @Test
    @DisplayName("Part 3: nameLength(\"Maria\") is 5")
    void nameMaria() {
        assertEquals(5, SafeOrders.nameLength("Maria"));
    }

    @Test
    @DisplayName("Part 3: nameLength(null) is 0")
    void nameNull() {
        assertEquals(0, SafeOrders.nameLength(null));
    }

    @Test
    @DisplayName("Part 3: the quantities \"2\" and \"3\" total 5")
    void totalGood() {
        assertEquals(5, SafeOrders.totalQuantity(new String[] {"2", "3"}));
    }

    @Test
    @DisplayName("Part 3: the quantities \"2\", \"two\" and \"4\" total 6")
    void totalWithAWord() {
        assertEquals(6, SafeOrders.totalQuantity(new String[] {"2", "two", "4"}));
    }

    @Test
    @DisplayName("Part 3: tryOrder(\"3\") is \"ordered 3; screen cleared\"")
    void tryOrderThree() {
        assertEquals("ordered 3; screen cleared", SafeOrders.tryOrder("3"));
    }

    @Test
    @DisplayName("Part 3: tryOrder(\"two\") is \"refused; screen cleared\"")
    void tryOrderWord() {
        assertEquals("refused; screen cleared", SafeOrders.tryOrder("two"));
    }
}
