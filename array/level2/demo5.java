package array.level2;

public class demo5 {
    public static void main(String[] args) {
        
        // INSERTION SORT 

        int[] arr = {7 , 4 , 2 , 3 , 5 };

        for(int i = 1 ; i < arr.length ; i++){

            for(int j = i ; j > 0 ; j--){

                if(arr[j-1] > arr[j]){
                    int temp = arr[j-1];
                    arr[j - 1] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
};
