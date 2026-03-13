package arrays;

public class KelementRotate {
    static void main() {
        int[] n = {2,3,4,1,2,8,3,5,4,7,6,3,2};

        int k = 4;
        k = k % n.length;

        int[] res = new int[n.length];
        int counter = 0;
        for(int i = k; i < n.length; i++){
            res[counter] = n[i];
            counter++;
        }

        for(int i = 0; i < k; i++){
            res[counter] = n[i];
            counter++;
        }
        for(int c : res){
            System.out.print(c + " ");
        }
    }
}
