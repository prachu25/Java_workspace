package EASY;

// 605 - CAN FLOWERS PLACE
public class CanPlaceFlower {

    public static boolean canFlowerPlace(int[] arr, int n) {

        if (n == 0)
            return true;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == 0) {

                if ((i == 0 || arr[i - 1] == 0) &&
                        (i == arr.length - 1 || arr[i + 1] == 0)) {

                    arr[i] = 1;
                    n--;
                }
            }

            if (n == 0) {
                return true;
            }
        }

        return false;

    }

}
