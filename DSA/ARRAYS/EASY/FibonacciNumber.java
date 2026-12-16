package EASY;

public class FibonacciNumber {
    public static void main(String[] args) {
        fibonacciSeries(5);
    }

    // find the fibonacii number
    public static int fibonacci(int num) {

        if (num <= 1) {
            return num;
        }

        return fibonacci(num - 1) + fibonacci(num - 2);
    }

    // generate fibonaccci series
    public static void fibonacciSeries(int n) {

        if (n == 0)
            return;

        int first = 0;
        int second = 1;

        for (int i = 0; i < n; i++) {

            System.out.print(first + " ");

            int next = first + second;
            first = second;
            second = next;
        }
    }

}
