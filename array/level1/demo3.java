package array.level1;

public class demo3 {
    public static void main(String[] args) {
    
        int [] arr = {2, 6, 4, 3, 8, 5 , 1};

        // Store value
        int SecondMin = Integer.MAX_VALUE;
        int FirstMin = Integer.MAX_VALUE;


        // Cleck each element
        for(int i = 0 ; i<arr.length ; i++){

            if(arr[i] <= FirstMin){
                int value = FirstMin;
                FirstMin = arr[i];
                SecondMin = value;
            }
        }

        // Out First Smallest number 
        System.out.println("1st Smallest number : " + FirstMin);

        // Out Second Smallest number 
        System.out.println("2nd Smallest number : "+SecondMin);
    }
}

