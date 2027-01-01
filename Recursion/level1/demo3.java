package Recursion.level1;

public class demo3 {
    public static void main(String[] args) {
        System.out.println(fact(-1));

        System.out.println(sumNum(5));
    }

    // Factriol 
    static int fact(int number){

        int num = number;

        // Base codition
        if(num == 1){
            return 1;
        }

        // Hendal error
        if(num < 1){
            
            return -1 ;
        };

        // Return value
        return num * fact(num - 1);
    };

    // Sum of nth Number

    static int sumNum(int number){

        int num = number;

        // Base codition
        if(num == 1){
            return 1;
        }

        // Hendal error
        if(num < 1){
            
            return -1 ;
        };

        // Return value
        return num + sumNum(num - 1);
    };
};
