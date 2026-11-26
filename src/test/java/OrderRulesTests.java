import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/** Part 4: methods that refuse bad orders by throwing, and one that turns refusals into words. */
class OrderRulesTests {

    /** Prices print with a decimal point, such as 37.50, on every computer. */
    @BeforeAll
    static void useDecimalPoints() {
        Locale.setDefault(Locale.US);
    }

    @Test
    @DisplayName("Part 4: checkQuantity(3) is 3")
    void checkThree() {
        assertEquals(3, OrderRules.checkQuantity(3));
    }

    @Test
    @DisplayName("Part 4: checkQuantity(20) is 20, the most allowed")
    void checkTwenty() {
        assertEquals(20, OrderRules.checkQuantity(20));
    }

    @Test
    @DisplayName("Part 4: checkQuantity(25) throws: \"Quantity must be 1 to 20, not 25\"")
    void checkTwentyFive() {
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> OrderRules.checkQuantity(25));
        assertEquals("Quantity must be 1 to 20, not 25", thrown.getMessage());
    }

    @Test
    @DisplayName("Part 4: checkQuantity(0) throws: \"Quantity must be 1 to 20, not 0\"")
    void checkZero() {
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> OrderRules.checkQuantity(0));
        assertEquals("Quantity must be 1 to 20, not 0", thrown.getMessage());
    }

    @Test
    @DisplayName("Part 4: pizzaPrice(\"small\") is 9.5")
    void priceSmall() {
        assertEquals(9.5, OrderRules.pizzaPrice("small"), 0.001);
    }

    @Test
    @DisplayName("Part 4: pizzaPrice(\"medium\") is 12.0")
    void priceMedium() {
        assertEquals(12.0, OrderRules.pizzaPrice("medium"), 0.001);
    }

    @Test
    @DisplayName("Part 4: pizzaPrice(\"large\") is 15.0")
    void priceLarge() {
        assertEquals(15.0, OrderRules.pizzaPrice("large"), 0.001);
    }

    @Test
    @DisplayName("Part 4: pizzaPrice(\"huge\") throws: \"Unknown size: huge\"")
    void priceHuge() {
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class, () -> OrderRules.pizzaPrice("huge"));
        assertEquals("Unknown size: huge", thrown.getMessage());
    }

    @Test
    @DisplayName("Part 4: orderSummary(\"large\", \"3\") is \"3 large: $45.00\"")
    void summaryGood() {
        assertEquals("3 large: $45.00", OrderRules.orderSummary("large", "3"));
    }

    @Test
    @DisplayName("Part 4: orderSummary(\"large\", \"two\") is \"Order refused: Quantity must be a whole number, not two\"")
    void summaryWord() {
        assertEquals("Order refused: Quantity must be a whole number, not two", OrderRules.orderSummary("large", "two"));
    }

    @Test
    @DisplayName("Part 4: orderSummary(\"large\", \"25\") is \"Order refused: Quantity must be 1 to 20, not 25\"")
    void summaryTooMany() {
        assertEquals("Order refused: Quantity must be 1 to 20, not 25", OrderRules.orderSummary("large", "25"));
    }

    @Test
    @DisplayName("Part 4: orderSummary(\"huge\", \"2\") is \"Order refused: Unknown size: huge\"")
    void summaryUnknownSize() {
        assertEquals("Order refused: Unknown size: huge", OrderRules.orderSummary("huge", "2"));
    }
}
