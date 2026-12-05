package lecture09;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class Ex2SeatsTest {
    @Test
    void parsesNumber() {
        assertEquals(2, Ex2Seats.parseSeats("2"));
        assertEquals(0, Ex2Seats.parseSeats("0"));
    }

    @Test
    void nonNumberThrowsNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> Ex2Seats.parseSeats("два"));
    }

    @Test
    void negativeThrowsIllegalArgument() {
        var e = assertThrows(IllegalArgumentException.class, () -> Ex2Seats.parseSeats("-1"));
        assertFalse(e instanceof NumberFormatException, "negative input should be your own IllegalArgumentException");
        assertEquals("Число мест не может быть отрицательным: -1", e.getMessage());
    }

    @Test
    void describeHandlesEachOutcome() {
        assertEquals("Мест: 3", Ex2Seats.describe("3"));
        assertEquals("Введите целое число", Ex2Seats.describe("два"));
        assertEquals("Число мест не может быть отрицательным: -5", Ex2Seats.describe("-5"));
    }
}
