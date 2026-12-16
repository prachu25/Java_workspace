package EASY;

import java.util.ArrayList;
import java.util.Arrays;

public class moveZero {
    public static void main(String[] args) {
        int[] arr = { 0, 1, 2, 0, 9, 3, 0, 4 };
        int[] ans = movesZeroEnd(arr);

        System.out.println(Arrays.toString(ans));

        System.out.println();
        System.out.println("-------- Method 2 ------");
        int[] move_zeros = { 0, 1, 0, 3, 0, 12 };
        int[] move_zero_ans = movesZerosATEnd(move_zeros);
        System.out.println(Arrays.toString(move_zero_ans));

    }

    // METHOD 1
    public static int[] movesZeroEnd(int[] arr) {

        int index = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }

        // Fill remaning element with zeros
        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }

        return arr;

    }

    // METHOD 2
    public static int[] movesZerosATEnd(int[] arr) {

        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                list.add(arr[i]);
            }
        }

        int[] ans = new int[arr.length];

        for (int i = 0; i < list.size(); i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }

}
