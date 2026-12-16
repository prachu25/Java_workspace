package EASY;

public class UniqueMiddleElement {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 2, 7 }; // here 3 is middle ele
        boolean ans = uniqueMidElement(arr);
        System.out.println(ans);
    }

    public static boolean uniqueMidElement(int[] arr) {

        int mid = arr.length / 2;
        int mid_ele = arr[mid];

        int cnt = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == mid_ele) {
                cnt++;
            }
        }

        if (cnt == 1) {
            return true;
        }

        return false;
    }

}
