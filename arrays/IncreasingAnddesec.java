package arrays;

public class IncreasingAnddesec {

    static void main() {
        int[] n= {3,-6,7,-1,2,5,7,8,9};

        //increasing order
        for(int i = 0; i < n.length-1; i++){
            for(int j = i+1; j < n.length-1; j++){
                if(n[i] > n[j]){
                    int temp = n[i];
                    n[i] = n[j];
                    n[j] = temp;
                }
            }
        }
        System.out.println("Array is increasing order: ");
        for(int num : n){
            System.out.print(num + " ");
        }

        //decreasing order
        for(int i = 0; i < n.length-1; i++){
            for(int j = i+1; j < n.length-1; j++){
                if(n[i] < n[j]){
                    int temp = n[i];
                    n[i] = n[j];
                    n[j] = temp;
                }
            }
        }
        System.out.println("Array is decreasing order: ");
        for(int num : n){
            System.out.print(num + " ");
        }

    }
}
