import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Part 2: each method compiles and runs, and gives a wrong answer until its logic error is fixed. */
class KitchenTests {

    @Test
    @DisplayName("Part 2: 8 guests eat 24 slices: pizzasFor(8) is 3")
    void pizzasForEight() {
        assertEquals(3, Kitchen.pizzasFor(8));
    }

    @Test
    @DisplayName("Part 2: 5 guests eat 15 slices, more than 1 pizza: pizzasFor(5) is 2")
    void pizzasForFive() {
        assertEquals(2, Kitchen.pizzasFor(5));
    }

    @Test
    @DisplayName("Part 2: no guests need no pizza: pizzasFor(0) is 0")
    void pizzasForNobody() {
        assertEquals(0, Kitchen.pizzasFor(0));
    }

    @Test
    @DisplayName("Part 2: the ratings 4, 5 and 5 average 4.666666666666667")
    void averageOfThree() {
        assertEquals(4.666666666666667, Kitchen.averageRating(new int[] {4, 5, 5}), 0.000001);
    }

    @Test
    @DisplayName("Part 2: the ratings 3 and 4 average 3.5")
    void averageOfTwo() {
        assertEquals(3.5, Kitchen.averageRating(new int[] {3, 4}), 0.000001);
    }

    @Test
    @DisplayName("Part 2: the shop is open at hour 11")
    void openAtEleven() {
        assertTrue(Kitchen.isOpen(11));
    }

    @Test
    @DisplayName("Part 2: the shop is open at hour 21")
    void openAtTwentyOne() {
        assertTrue(Kitchen.isOpen(21));
    }

    @Test
    @DisplayName("Part 2: the shop is closed at hour 22")
    void closedAtTwentyTwo() {
        assertFalse(Kitchen.isOpen(22));
    }

    @Test
    @DisplayName("Part 2: the shop is closed at hour 9")
    void closedAtNine() {
        assertFalse(Kitchen.isOpen(9));
    }

    @Test
    @DisplayName("Part 2: the largest of 2, 7 and 3 is 7")
    void largestInTheMiddle() {
        assertEquals(7, Kitchen.largestOrder(new int[] {2, 7, 3}));
    }

    @Test
    @DisplayName("Part 2: the largest of 2, 3 and 9 is 9, the last order")
    void largestAtTheEnd() {
        assertEquals(9, Kitchen.largestOrder(new int[] {2, 3, 9}));
    }
}
