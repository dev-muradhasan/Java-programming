import java.util.Scanner;

public class RectangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the height: ");
        int height = input.nextInt();
        System.out.println("Enter the width: ");
        int width = input.nextInt();
        int area = height * width;
        System.out.println("The area of the Rectangle is: " + area);
        input.close();
    }
}