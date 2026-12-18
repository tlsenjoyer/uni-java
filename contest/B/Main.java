import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    String str = input.nextLine();

    int maxLength = 1;
    int currentLength = 1;
    char[] chars = str.toCharArray();

    for (int i = 0; i < chars.length - 1; i++) {
      char current = chars[i];
      char next = chars[i + 1];

      // ABCAAAAANN
      if (current == next) {
        if (currentLength == 0)
          currentLength = 2;
        else
          currentLength++;
      } else {
        currentLength = 1;
      }
      maxLength = Integer.max(maxLength, currentLength);
    }

    System.out.println(maxLength);

    input.close();
  }
}
