package lecture09;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class Ex5WaitingReportTest {
    static final String SAMPLE = """
            CONFIRMED Анна
            WAITING Борис
            CANCELLED Вера
            WAITING Глеб
            CONFIRMED Дина
            """;

    @TempDir Path dir;

    @Test
    void countsWaitingWithoutClosing() {
        var closed = new AtomicBoolean();
        Stream<String> lines = SAMPLE.lines().onClose(() -> closed.set(true));
        assertEquals(2, Ex5WaitingReport.countWaiting(lines));
        assertFalse(closed.get(), "countWaiting must not close a stream it didn't open");
    }

    @Test
    void doesNotCountWaitingWithoutSpace() {
        assertEquals(0, Ex5WaitingReport.countWaiting(Stream.of("WAITINGБорис", "waiting Глеб")));
    }

    @Test
    void countsInFile() throws Exception {
        Path f = dir.resolve("registrations.txt");
        Files.writeString(f, SAMPLE, StandardCharsets.UTF_8);
        assertEquals(2, Ex5WaitingReport.countWaitingInFile(f));
        Files.writeString(f, "", StandardCharsets.UTF_8);
        assertEquals(0, Ex5WaitingReport.countWaitingInFile(f));
    }

    @Test
    void writesReport() throws Exception {
        Path src = dir.resolve("registrations.txt");
        Path out = dir.resolve("report.txt");
        Files.writeString(src, SAMPLE, StandardCharsets.UTF_8);
        Ex5WaitingReport.writeReport(src, out);
        assertEquals("В листе ожидания: 2\n", Files.readString(out, StandardCharsets.UTF_8));
    }

    @Test
    void failedReadKeepsOldReport() throws Exception {
        Path out = dir.resolve("report.txt");
        Files.writeString(out, "вчерашний отчёт\n", StandardCharsets.UTF_8);
        assertThrows(IOException.class, () -> Ex5WaitingReport.writeReport(dir.resolve("missing.txt"), out));
        assertEquals("вчерашний отчёт\n", Files.readString(out, StandardCharsets.UTF_8));
    }
}
