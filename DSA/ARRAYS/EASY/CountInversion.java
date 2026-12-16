package EASY;

public class CountInversion {

    public static void main(String[] args) {
        int[] arr = { 5, 3, 2, 4, 1 };
        int ans = countInversion(arr);
        System.out.println(ans);
    }

    public static int countInversion(int[] arr) {

        int cnt = 0;

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] > arr[j]) {
                    cnt++;
                }
            }
        }

        return cnt;
    }

}
