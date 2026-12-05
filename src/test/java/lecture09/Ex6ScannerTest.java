package lecture09;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Scanner;
import org.junit.jupiter.api.Test;

class Ex6ScannerTest {
    @Test
    void readsInt() {
        assertEquals("Мест: 2", Ex6Scanner.readSeatChange(new Scanner("2\n")));
    }

    @Test
    void rejectsWordAndConsumesIt() {
        var in = new Scanner("два 3\n");
        assertEquals("Введите целое число", Ex6Scanner.readSeatChange(in));
        assertEquals("Мест: 3", Ex6Scanner.readSeatChange(in));
    }

    @Test
    void emptyInput() {
        assertEquals("Нет ввода", Ex6Scanner.readSeatChange(new Scanner("")));
    }
}
