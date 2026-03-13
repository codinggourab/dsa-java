package arrays;

import java.util.Arrays;
import java.util.Scanner;

import static java.lang.System.in;

public class MultiDimensional {
    static void main() {
//        Scanner sc = new Scanner(System.in);
//        int[][] arr2d = new int[3][3];


        int[][] arr = {
                {1, 2, 3, 4},
                {5, 6},
                {7, 8, 9}
        };
//        for(int row = 0; row < arr2d.length; row++){
//            for(int col = 0; col < arr2d[row].length; col++){
//                arr2d[row][col] = sc.nextInt();
//            }
//        }
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }
//        for(int rowe = 0; rowe < arr2d.length; rowe++){
//            System.out.println(Arrays.toString(arr2d[rowe]));
//        }

//        for(int[] a : arr2d){
//            System.out.println(Arrays.toString(a));
//        }
//    }
    }

    ;
}
