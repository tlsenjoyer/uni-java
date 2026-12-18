import java.util.Arrays;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    int n = input.nextInt();

    int[] numbers = new int[n];
    for (int i = 0; i < n - 1; i++) {
      numbers[i] = input.nextInt();
    }
    Arrays.sort(numbers);

    // [0,1,2,4,5]
    int answer = n;
    for (int i = 0; i < n - 1; i++) {
      if (numbers[i + 1] != numbers[i] + 1) {
        answer = i + 1;
        break;
      }
    }

    System.out.println(answer);

    input.close();
  }
}
