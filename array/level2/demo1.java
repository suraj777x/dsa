package array.level2;

public class demo1 {
    public static void main(String[] args) {

        // Topic --> Fibonacci Series
        
        // Blue print of Array
        long[] arr = new long[50];

        // Store 1st and 2nd element
        arr[0] = 0;
        arr[1] = 1;

        // Fibonacci Series --> Store element in array
        for(int i = 2 ; i< arr.length ; i ++){

            arr[i] = arr[i-1] + arr[i-2] ;
        }

        // Out array
        for(int i = 0 ; i < arr.length ; i++){
            System.out.print(arr[i] + " ");
        }

    }
}
