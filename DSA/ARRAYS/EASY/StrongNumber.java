package EASY;

public class StrongNumber {

    public static boolean isStrongNumber(int num) {

        int original = num;
        int sum = 0;

        while (num > 0) {

            int rem = num % 10;

            int fact = 1;

            for (int i = 1; i <= rem; i++) {
                fact = fact * i;
            }

            sum = sum * fact;

            num = num / 10;

        }

        return sum == original;
    }

}
