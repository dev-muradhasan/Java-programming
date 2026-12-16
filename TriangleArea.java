import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a: ");
        double a = input.nextDouble();

        System.out.println("Enter b: ");
        double b = input.nextDouble();

        System.out.println("Enter c: ");
        double c = input.nextDouble();

        double S = (a + b + c) / 2;
        
        if((a + b) > c && (b + c) > a && (c + a) > b){
            double area = Math.sqrt(S * (S - a) * (S - b) * (S - c));
            System.out.println("The area of the Triangle is: " + area);
        } 
        else {
            System.out.println("The Triangle is not possible!");
        }
        input.close();
    }
}
