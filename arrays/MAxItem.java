package arrays;

public class MAxItem {
    static void main(String[] args) {
        int[] arr = {1, 5 , 8, 3, 1};
        System.out.println(max(arr));
    }

    static int max(int[] arr){
        int maxm = arr[0];
        for(int i = 0; i < arr.length-1; i++){
            if(arr[i] > maxm){
                maxm = arr[i];
            }
        }
        return maxm;
    }
}
