package Recursion.level1;

public class demo2 {
    public static void main(String[] args) {
        
        // even(20);
        odd(10);
    }

    // Even Number 2 to n

    static void even(int number){

        int num = number;

        if(num <= 1){
            return ;
        }

        even(num - 1);

        if((num % 2) == 0){
            System.out.println(num);
        }

    }

        // Odd number

    static void odd(int number){

        int num = number;

        if(num <= 0){
            return ;
        }

        odd(num - 1);

        if((num % 2) != 0){
            System.out.println(num);
        }
    }

}
