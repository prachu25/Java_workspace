package EASY;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class SecondSmallestElement {
    public static void main(String[] args) {
        int[] arr = { 10, 5, 20, 3, 8 };
        int ans = findSecondSmall(arr);
        System.out.println("Second Small: " + ans);

        System.out.println();

        int[] dup_arr = { 1, 2, 2, 3, 4, 4, 5 };
        int[] ans1 = removeDuplicate(dup_arr);
        System.out.println(Arrays.toString(ans1));

        System.out.println();

    }

    public static int findSecondSmall(int[] arr) {
        int small = Integer.MAX_VALUE;
        int second_small = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < small) {
                second_small = small;
                small = arr[i];
            } else if (arr[i] < second_small && arr[i] != small) {
                second_small = arr[i];
            }
        }

        return second_small;
    }

    public static int[] removeDuplicate(int[] arr) {

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }

        int[] ans = new int[set.size()];

        int index = 0;
        for (int num : set) {
            ans[index] = num;
            index++;
        }

        return ans;
    }

}
