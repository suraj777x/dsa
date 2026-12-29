package array.level1;

public class demo2 {
    public static void main(String[] args) {
    
        int [] arr = {2, 6, 4, 3, 8, 5 , 1};

        // Store value
        int SecondMax = Integer.MIN_VALUE;
        int FirstMax = Integer.MIN_VALUE;


        // Cleck each element
        for(int i = 0 ; i<arr.length ; i++){

            if(arr[i] >= FirstMax){
                int value = FirstMax;
                FirstMax = arr[i];
                SecondMax = value;
            }
        }

        // Out First Largest number in array
        System.out.println("1st largest number : " + FirstMax);

        // Out Second Largest number in array
        System.out.println("2nd largest number : "+SecondMax);
    }
}
