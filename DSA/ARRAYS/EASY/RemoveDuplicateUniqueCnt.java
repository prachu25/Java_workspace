package EASY;

import java.util.ArrayList;

public class RemoveDuplicateUniqueCnt {
    public static void main(String[] args) {
        int[] arr = { 1, 1, 2 };
        int ans = removeDuplicate(arr);
        System.out.println(ans);
    }

    public static int removeDuplicate(int[] arr) {

        ArrayList<Integer> list = new ArrayList<>();

        for (int i : arr) {
            if (!list.contains(i)) {
                list.add(i);
            }
        }

        for (int i = 0; i < list.size(); i++) {
            arr[i] = list.get(i);
        }

        return list.size();

    }

}
