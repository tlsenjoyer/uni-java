package lecture09;

import java.io.IOException;

/** Checked, because it extends IOException. Keeps the original failure as its cause. */
public class ExportReadException extends IOException {
    public ExportReadException(String message, Throwable cause) {
        super(message, cause);
    }
}
