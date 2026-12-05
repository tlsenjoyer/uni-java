package lecture09;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Queue;

/**
 * Exercise 3: checked exceptions and throws (lecture section 9).
 * The signatures below are deliberately missing their throws clauses.
 * Add one only where the compiler requires it, and nowhere else.
 */
public class Ex3Invitation {

  /**
   * If the service is unavailable, throw WaitlistUnavailableException("Сервис
   * недоступен").
   * Otherwise return waiting.poll(), which may be null.
   */
  public static String nextName(Queue<String> waiting, boolean serviceAvailable) throws WaitlistUnavailableException {
    if (!serviceAvailable)
      throw new WaitlistUnavailableException("Сервис недоступен");

    return waiting.poll();
  }

  /**
   * Uses nextName: returns "Никто не ждёт" for null, otherwise "Приглашение: " +
   * name. No try/catch here.
   */
  public static String invitationText(Queue<String> waiting, boolean serviceAvailable)
      throws WaitlistUnavailableException {
    String name = nextName(waiting, serviceAvailable);

    if (name == null)
      return "Никто не ждёт";
    return "Приглашение: " + name;
  }

  /**
   * Uses invitationText. On WaitlistUnavailableException, returns "Не удалось
   * получить список. Повторите позже".
   */
  public static String showInvitation(Queue<String> waiting, boolean serviceAvailable) {
    try {
      return invitationText(waiting, serviceAvailable);
    } catch (WaitlistUnavailableException e) {
      return "Не удалось получить список. Повторите позже";
    }
  }
}
