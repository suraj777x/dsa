package array.level2;

public class demo3 {
    public static void main(String[] args) {

        // SHORTING ARRAY METHOD -> 1

        int[] arr = {9, 7, 3, 1, 6};

        int index = 0;

        for(int i = 0 ; i< arr.length-1; i++){
            
            for(int j = i ; j < arr.length ; j++){
                if(arr[j] <= arr[index]){
                index = j;
            };
            
            };

            int temp = arr[i];
            arr[i] = arr[index];
            arr[index] = temp;

            index = i+1 ;
        }
        
        for(int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
    }
    
}