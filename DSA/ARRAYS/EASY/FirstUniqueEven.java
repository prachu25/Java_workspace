package EASY;

import java.util.ArrayList;

public class FirstUniqueEven {
    public static void main(String[] args) {
        int[] arr = { 3, 4, 2, 5, 4, 6 };
        int ans = firstUniqueEven(arr);
        System.out.println(ans);
    }

    public static int firstUniqueEven(int[] arr) {

        // ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            int cnt = 0;

            if (arr[i] % 2 == 0) {

                for (int j = 0; j < arr.length; j++) {
                    if (arr[i] == arr[j]) {
                        cnt++;
                    }
                }
            }

            if (cnt == 1) {
                return arr[i];
            }
        }

        return -1;

    }

}
