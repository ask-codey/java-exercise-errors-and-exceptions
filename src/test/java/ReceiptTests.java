import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** Part 1. These tests can only run once Receipt.java compiles. */
class ReceiptTests {

    /** Prices print with a decimal point, such as 37.50, on every computer. */
    @BeforeAll
    static void useDecimalPoints() {
        Locale.setDefault(Locale.US);
    }

    @Test
    @DisplayName("Part 1: lineTotal(3, 12.50) is 37.5")
    void lineTotalOfThree() {
        assertEquals(37.5, Receipt.lineTotal(3, 12.50), 0.001);
    }

    @Test
    @DisplayName("Part 1: lineTotal(1, 9.50) is 9.5")
    void lineTotalOfOne() {
        assertEquals(9.5, Receipt.lineTotal(1, 9.50), 0.001);
    }

    @Test
    @DisplayName("Part 1: receiptLine(\"Margherita\", 3, 12.50) is \"3 x Margherita: $37.50\"")
    void receiptLineMargherita() {
        assertEquals("3 x Margherita: $37.50", Receipt.receiptLine("Margherita", 3, 12.50));
    }

    @Test
    @DisplayName("Part 1: receiptLine(\"Veggie\", 1, 11.00) is \"1 x Veggie: $11.00\"")
    void receiptLineVeggie() {
        assertEquals("1 x Veggie: $11.00", Receipt.receiptLine("Veggie", 1, 11.00));
    }

    @Test
    @DisplayName("Part 1: quantityFrom(\"3\") is 3")
    void quantityFromThree() {
        assertEquals(3, Receipt.quantityFrom("3"));
    }

    @Test
    @DisplayName("Part 1: quantityFrom(\"12\") is 12")
    void quantityFromTwelve() {
        assertEquals(12, Receipt.quantityFrom("12"));
    }
}
