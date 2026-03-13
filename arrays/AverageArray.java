package arrays;

public class AverageArray {
    static void main() {
        int[] arr = {5,2,3,7};

        int n = arr.length;
        int res = 0;

        for(int i = 0; i < n; i++){
            res += arr[i];
        }
        int avg = res / n;

        System.out.println("Average is : " + avg);
    }
}
