package array.level3;

public class demo {
    public static void main(String[] args) {
        
        // BINARY SEARCH --> INCREASING ORDER ARRAY

        int[] arr = {2, 4, 5, 7, 11, 17, 18 , 19 , 23 , 27 , 30};

        // Set data  --> input elemennt and out index;
        
        int searchEle = 30;   
        int strart = 0;
        int end = arr.length-1;


        while (true) {
            
            // Stop condition 
            if(strart >= end){
                System.out.println("no present element");
                return ;
            }

            int mid = (strart + end)/2;

            // Left side 
            if(searchEle <= arr[mid]){

                if(searchEle == arr[mid]){
                    System.out.println(mid);
                    return ;
                };

                end = mid;
            }

            // Right side
            else if (searchEle > arr[mid]){

                if(searchEle == arr[mid + 1]){
                    System.out.println(mid+1);
                    return ;
                };

                strart = mid + 1;
            };
        }
    }
    
}
