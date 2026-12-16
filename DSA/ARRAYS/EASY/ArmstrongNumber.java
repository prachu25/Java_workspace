package EASY;

public class ArmstrongNumber {
    public static void main(String[] args) {
        int num = 3700;
        boolean ans = isArmstrongNumber(num);

        System.out.println(ans);
    }

    public static boolean isArmstrongNumber(int num) {

        int original = num;
        int sum = 0;
        int digits = String.valueOf(num).length(); // count length of so accoring to that we can make a cube or square.

        while (num > 0) {
            int d = num % 10;

            sum += Math.pow(d, digits);
            num = num / 10;
        }

        return sum == original;

    }

}
