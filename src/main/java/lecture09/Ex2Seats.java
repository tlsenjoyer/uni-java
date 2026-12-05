package lecture09;

/** Exercise 2: unchecked exceptions, catch order (lecture section 7). */
public class Ex2Seats {

    /**
     * Parses a seat change typed by the organizer, e.g. "2".
     * - Non-numeric input: let Integer.parseInt throw its NumberFormatException.
     * - Negative number: throw IllegalArgumentException with the message
     *   "Число мест не может быть отрицательным: " + value
     */
    public static int parseSeats(String text) {
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Calls parseSeats and returns a message for the screen:
     * - success:                  "Мест: " + n
     * - NumberFormatException:    "Введите целое число"
     * - IllegalArgumentException: the exception's message
     * Write two separate catch blocks. Try both orders and see which one compiles.
     */
    public static String describe(String text) {
        throw new UnsupportedOperationException("TODO");
    }
}
