package arrays;

public class MinItem {
    static void main() {
        int[] arr = {5, 9, 8, 1, 2, 7};

        int min = arr[0];
        for(int i = 0; i < arr.length - 1; i++){
            if(arr[i] < min){
                min = arr[i];
            }
        }

        System.out.println("Minimum element is : " + min);
    }
}
