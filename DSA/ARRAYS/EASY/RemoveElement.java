package EASY;

public class RemoveElement {
    public static void main(String[] args) {
        int[] arr = { 0, 1, 2, 2, 3, 0, 4, 2 };
        int ans = removeElement(arr, 2);
        System.out.println(ans);
    }

    public static int removeElement(int[] arr, int val) {

        int k = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] != val) {
                arr[k] = arr[i];
                k++;
            }
        }

        return k;

    }

}
