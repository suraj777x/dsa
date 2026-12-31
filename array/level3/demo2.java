package array.level3;

public class demo2 {
    public static void main(String[] args) {

        // Binary Search --> Decreasing Order Array

        int[] arr = {6, 5, 4, 3, 3, 3, 3, 2};

        int start = 0;
        int end = arr.length - 1;
        int searchEle = 2;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (searchEle == arr[mid]) {
                System.out.println("Element found at index: " + mid);
                return;
            }

            // Right side (smaller elements)
            if (searchEle < arr[mid]) {
                start = mid + 1;
            }

            // Left side (greater elements)
            else {
                end = mid - 1;
            }
        }

        System.out.println("Element not present");
    }
}