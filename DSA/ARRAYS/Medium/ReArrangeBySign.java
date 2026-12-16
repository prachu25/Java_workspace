import java.util.ArrayList;
import java.util.Arrays;

public class ReArrangeBySign {
    public static void main(String[] args) {
        int[] arr = { 3, 4, -2, 5, -1, -3 };
        int[] ans = rearrangeArray(arr);

        System.out.println(Arrays.toString(ans));
    }

    public static int[] rearrangeArray(int[] arr) {

        ArrayList<Integer> pos = new ArrayList<>();
        ArrayList<Integer> neg = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                pos.add(arr[i]);
            } else {
                neg.add(arr[i]);
            }
        }

        int p = 0, q = 0;

        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {
                arr[i] = pos.get(p++);
            } else {
                arr[i] = neg.get(q++);
            }
        }

        return arr;

    }

    // Time Complexity = o(n)
    // Space complexity = o(n)

}
