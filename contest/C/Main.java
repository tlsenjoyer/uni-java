import java.util.HashSet;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    HashSet<Integer> numbers = new HashSet<>();

    int n = input.nextInt();
    for (int i = 0; i < n; i++) {
      numbers.add(input.nextInt());
    }

    System.out.println(numbers.size());

    input.close();
  }
}
