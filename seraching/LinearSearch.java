package seraching;

public class LinearSearch {
    static void main() {
        int[] arr = {5, 3, -6, 4, 1, 8, -1, -3};
        int key = 4;
//        System.out.println("The item " + key + " at position: " + Linear(arr, key));
//        System.out.println("The item " + key + " at position: " + Linear2(arr, key));
    }

//    serach the target and return the element
//    static int Linear2(int[] arr, int key){
//        if(arr.length == 0){
//            return -1;
//        }
//        //run a for loop
//        for(int i : arr){
//            if(i == key){
//                return i;
//            }
//        }
//        return -1;
//    }


    // search in the array: return the index if item found
    // otherwise if item not found return - 1
//    static int Linear(int[] arr, int key){
//        if(arr.length == 0){
//            return -1;
//        }
//        //run a for loop
//        for(int i = 0; i < arr.length - 1; i++){
//            if(arr[i] == key){
//                return i;
//            }
//        }
//        return -1;
//    }
}
