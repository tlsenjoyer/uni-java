package lecture09;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayDeque;
import java.util.List;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.Test;

class Ex1WaitlistTest {
    @Test
    void returnsAndRemovesFirst() {
        var q = new ArrayDeque<>(List.of("Борис", "Глеб"));
        assertEquals("Борис", Ex1Waitlist.takeNext(q));
        assertEquals(List.of("Глеб"), List.copyOf(q));
    }

    @Test
    void emptyQueueThrowsWithMessage() {
        var e = assertThrows(NoSuchElementException.class, () -> Ex1Waitlist.takeNext(new ArrayDeque<>()));
        assertEquals("Лист ожидания пуст", e.getMessage());
    }
}
