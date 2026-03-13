package arrays;

public class SecondSmallest {
    static void main() {
        int[] arr = {5, 9, 8, 1, 2, 7};

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }

        }
        System.out.println("Second largest: " + arr[arr.length - 2]);
        System.out.println("second smallest : " + arr[1]);
    }
}
