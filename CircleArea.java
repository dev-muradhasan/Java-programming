import java.util.Scanner;

public class CircleArea {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the radius: ");
        double r = input.nextDouble();
        double area = Math.PI * r * r;
        System.out.println("The area of the Circle is: " + area);
        input.close();
    }
}

