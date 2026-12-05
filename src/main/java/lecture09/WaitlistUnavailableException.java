package lecture09;

/** A checked exception: it extends Exception, not RuntimeException. */
public class WaitlistUnavailableException extends Exception {
    public WaitlistUnavailableException(String message) {
        super(message);
    }
}
