package EASY;

import java.util.HashMap;
import java.util.Map;

public class CountFrequencyEle {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 2, 3, 1, 4, 2 };
        int[][] result = frequencyCount(arr);

        for (int[] pair : result) {
            System.out.println(pair[0] + " -> " + pair[1]);
        }

    }

    public static int[][] frequencyCount(int[] arr) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int[][] ans = new int[map.size()][2];

        int i = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            ans[i][0] = entry.getKey();
            ans[i][1] = entry.getValue();
            i++;
        }

        return ans;
    }

}
