package arrays;

import java.util.Arrays;

public class PassFunction {
    static void main() {
        int[] nums = {3, 4, 5, 8, 9};
        System.out.println(Arrays.toString(nums));
        change(nums);
        System.out.println(Arrays.toString(nums));
    }

    static void change(int[] arr){
        arr[0] = 99;
    }
}
