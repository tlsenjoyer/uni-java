package lecture09;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class Ex4ReadExportTest {
    @TempDir Path dir;

    @Test
    void readsExistingFile() throws Exception {
        Path f = dir.resolve("registrations.txt");
        Files.writeString(f, "WAITING Борис\n", StandardCharsets.UTF_8);
        assertEquals("WAITING Борис\n", Ex4ReadExport.readSmallExport(f));
    }

    @Test
    void missingFileIsWrappedWithCause() {
        Path missing = dir.resolve("missing.txt");
        var e = assertThrows(ExportReadException.class, () -> Ex4ReadExport.readSmallExport(missing));
        assertEquals("Не удалось прочитать выгрузку " + missing, e.getMessage());
        assertInstanceOf(NoSuchFileException.class, e.getCause());
    }
}
