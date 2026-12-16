package EASY;

public class SingleNumber {
    public static void main(String[] args) {
        int[] arr = { 4, 2, 3, 3, 4, 2 };
        // int ans = findSingleNum(arr);

        int ans = singleElement(arr);

        System.out.println("Single Number: " + ans);

    }

    public static int findSingleNum(int[] arr) {

        for (int i = 0; i < arr.length; i++) {
            int cnt = 0;

            for (int j = 0; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    cnt++;
                }
            }

            if (cnt == 1) {
                return arr[i]; // print single element
            }
        }

        return -1; // Not Found
    }

    // SIMPLER WAY
    public static int singleElement(int[] arr) {

        int xorr = 0;

        for (int i = 0; i < arr.length; i++) {
            xorr = xorr ^ arr[i];
        }
        return xorr;

    }

}
