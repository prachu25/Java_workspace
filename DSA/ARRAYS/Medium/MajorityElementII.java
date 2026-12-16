import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class MajorityElementII {
    public static void main(String[] args) {

        int[] arr = { 3, 2, 3 };

        List<Integer> ans = majorityElement(arr);

        System.out.println(ans);
    }

    public static List<Integer> majorityElement(int[] arr) {

        Set<Integer> set = new HashSet<>();

        int x = arr.length / 3;

        for (int i = 0; i < arr.length; i++) {

            int cnt = 0;

            for (int j = 0; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    cnt++;
                }
            }

            if (cnt > x) {
                set.add(arr[i]);
            }

        }

        return new ArrayList<>(set);

    }

}
