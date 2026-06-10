import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        fibonacci(args);
    }

    public static void fibonacci(String[] args) {
        List<Integer> fibonacciSequence = new ArrayList<>();
        {
            fibonacciSequence.add(0);
            fibonacciSequence.add(1);
        }
        Scanner scanner = new Scanner(System.in);
        int nthValue = scanner.nextInt();

        for(int i = 2; i < nthValue; i++) {
            int value = 0;
            value = fibonacciSequence.get(i-1) + fibonacciSequence.get(i-2);
            fibonacciSequence.add(value);
        }

        scanner.close();
        System.out.println("The value for the " + nthValue + "th value is " + fibonacciSequence.get(nthValue-1));
        System.out.println(fibonacciSequence);
    }
}
