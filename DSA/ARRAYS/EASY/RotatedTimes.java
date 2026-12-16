package EASY;

public class RotatedTimes {
    public static void main(String[] args) {
        int[] arr = { 4, 5, 6, 7, 0, 1, 2, 3 };
        int ans = findRotatedTimes(arr);
        System.out.println("array rotated: " + ans + " times");
    }

    public static int findRotatedTimes(int[] arr) {

        int min = Integer.MAX_VALUE;
        int index = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
                index = i;
            }
        }

        return index;

    }

}
