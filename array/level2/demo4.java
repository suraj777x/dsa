package array.level2;

public class demo4 {
    public static void main(String[] args) {
        // BUBBLE SHORTING

        int [] arr = {7 , 4 , 8 , 5 , 3};


        for(int i = 0 ; i <arr.length ; i++){
            

            for(int j = 0; j < arr.length - 1 ; j++){

                if(arr[j+1] < arr[j]){
                int temp = arr[j];
                arr[j] = arr[j+1];
                arr[j+1] = temp;  
            };

            }
        }

        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}

