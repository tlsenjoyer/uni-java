package lecture09;

import java.nio.file.Path;
import java.util.stream.Stream;

/** Exercise 5: Files.lines, try-with-resources, and writing (lecture sections 14, 16 and 18). */
public class Ex5WaitingReport {

    /** Counts lines that start with "WAITING ". Must NOT close the stream: the caller owns it. */
    public static long countWaiting(Stream<String> lines) {
        throw new UnsupportedOperationException("TODO");
    }

    /** Opens the file with Files.lines (UTF-8), counts with countWaiting, and makes sure the file gets closed. */
    public static long countWaitingInFile(Path source) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Counts waiting lines in source, then writes "В листе ожидания: N\n" to target (UTF-8).
     * If reading fails, the exception must propagate and target must stay untouched.
     */
    public static void writeReport(Path source, Path target) {
        throw new UnsupportedOperationException("TODO");
    }
}
