package array.level1;

public class demo {
    public static void main(String[] args) {

        // Print a array 
        int[] arr = {6 , 11 , 7 , 4 , 8 , 9};

        // Reverce print 
        for(int i = arr.length-1  ; i>=0  ; i --){
            System.out.print(arr[i] + " ");
        }

        System.out.println();
        // Noraml print 
        for(int i = 0 ; i< arr.length ; i++){
            System.out.print(arr[i]  + " ");
        }
    } 
}