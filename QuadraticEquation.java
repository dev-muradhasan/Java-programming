import java.util.Scanner;

public class QuadraticEquation {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a: ");
        double a = input.nextDouble();

        System.out.println("Enter b: ");
        double b = input.nextDouble();

        System.out.println("Enter c: ");
        double c = input.nextDouble();

        double D = b * b - 4 * a * c;

        if (D > 0) {
            double root1 = (-b + Math.sqrt(D)) / (2 * a);
            double root2 = (-b - Math.sqrt(D)) / (2 * a);
            System.out.println("Two roots: " + root1 + " and " + root2);
        }
        else if (D == 0) {
            double root = - b / (2 * a);
            System.out.println("Two equal roots: " + root);
        }
        else {
            System.out.println("Roots are imaginary.");
        }
        input.close();
    }
}