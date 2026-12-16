package EASY;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LeaderInArr {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 5, 3, 2, 1 };
        List<Integer> ans = leaders(arr);
        System.out.println(ans);
    }

    public static List<Integer> leaders(int[] arr) {

        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            boolean leader = true;

            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[i]) {
                    leader = false;
                    break;
                }
            }

            if (leader) {
                ans.add(arr[i]);
            }
        }

        return ans;

    }

}
