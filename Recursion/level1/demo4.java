package Recursion.level1;

public class demo4{
    public static void main(String[] args) {
        System.out.println(sumPower(3)); // 32
        System.out.println(squSum(5)); // 55
    }

    // n = 3 --> 3^3 + 2^2 + 1^1 = 3*3*3 + 2*2 + 1*1 = 32
    
    static double sumPower(int number){

        int num = number;

        // Base condition (Stope)
        if(num == 1){
            return 1;
        };

        // error hendal
        if(num < 1){
            return -1;
        }

        // Output return
        return Math.pow(num, num) + sumPower(num - 1);

    };

    // Sum of square of n number --> 1^2 + 2^2 + 3^2 ...n^2
    // e.g: 5^2 + 4^2 + 3^2 + 2^2 + 1^2 = 55

    static int squSum(int number){
        int num = number;

        // base condition
        if(num == 1){
            return 1;
        }

        // error hendal
        if(num < 1){
            return -1;
        }

        // Output return 
        return num * num + squSum(num - 1); 
    }
}