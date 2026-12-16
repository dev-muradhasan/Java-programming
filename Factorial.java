import java.util.Scanner;

public class Factorial {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a Positive integer: ");
        int num = input.nextInt();

        long factorial = 1;

        if ( num >= 1) {
            for (int i = 1; i <= num; i++) {
                factorial = factorial * i;
            }
            System.out.println("Factorial of " + num + " is: " + factorial);
        } else {
            System.out.println("Please Enter a positive integer!");
        }
        input.close();
    }
}
