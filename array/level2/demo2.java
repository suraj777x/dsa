package array.level2;


public class demo2 {
    public static void main(String[] args) {

        // REVERSE ARRAY

        int[] arr = {2, 7, 4, 11, 5, 8};

        int start = 0;
        int end = arr.length - 1;
        
        while (start < end) {

            int tem = arr[start];
            arr[start] = arr[end];
            arr[end] = tem;

            start++;
            end--;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}