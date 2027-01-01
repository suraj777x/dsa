package Recursion.level1;

public class demo {
    public static void main(String[] args) {
        // reversCount(52);
        // birthday(5);
        coutn(12);
    }

    // n to 1 print

    static void reversCount(int num){

        int n = num;
        if(n <= 1){
            System.out.println(1);

            return ;
        }

        System.out.println(n);

        reversCount(n-1);
    };

    // Birthday like --> lest 3 , lest 2, lest 11 and Happy Birthday

    static void birthday(int days){
        int day = days;


        if(day == 0){
            System.out.println("Happy Birthday");
            return ;
        }

        System.out.println(day + " Days lest for birthday");

        birthday(days - 1);

    };

    // Coutn 1 to n;

    static void coutn(int number){
        
        if(number <= 0){
            System.out.println(0);

            return ;
        }

        coutn(number - 1);

        System.out.println(number);
    };

}
