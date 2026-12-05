package lecture09;

import java.nio.file.Path;

/** Exercise 4: wrapping with a cause (lecture sections 12 and 17). */
public class Ex4ReadExport {

    /**
     * Reads the whole file as UTF-8 with Files.readString.
     * If that throws IOException, throw ExportReadException with the message
     * "Не удалось прочитать выгрузку " + source, keeping the original exception as the cause.
     * Fix the signature as needed.
     */
    public static String readSmallExport(Path source) {
        throw new UnsupportedOperationException("TODO");
    }
}
