package EASY;

public class Basic {

    public static void main(String[] args) {
        int ans = reverseNum(12345);
        System.out.println("Answer: " + ans);

        System.out.println();

        int n = 1213;
        boolean checkAns = checkPalindromeOrNot(n);
        System.out.println("answer: " + checkAns);
    }

    public static int reverseNum(int num) {

        int rev = 0;

        while (num != 0) {
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }

        return rev;
    }

    public static boolean checkPalindromeOrNot(int num) {

        int dup = num;
        int rev = 0;

        while (num != 0) {
            int digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }

        if (rev == dup) {
            return true;
        }

        return false;
    }

    // find factorial of number
    public static int factorial(int num) {

        if (num <= 1) {
            return 1;
        }

        return num * factorial(num - 1);

    }

}
