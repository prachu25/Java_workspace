import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ThreeSum {

    public List<List<Integer>> threeSum(int[] arr) {

        List<List<Integer>> result = new ArrayList<>();

        Set<List<Integer>> set = new HashSet<>();

        for (int i = 0; i < arr.length - 2; i++) {

            for (int j = i + 1; j < arr.length - 1; j++) {

                for (int k = j + 1; k < arr.length; k++) {

                    if (arr[i] + arr[j] + arr[k] == 0) {

                        List<Integer> temp = Arrays.asList(arr[i], arr[j], arr[k]);

                        Collections.sort(temp);
                        set.add(temp);
                    }

                }
            }
        }

        result.addAll(set);
        return result;
    }

}
