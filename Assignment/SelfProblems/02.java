// 2. Perimeter of a Rectangle
// Write a program to calculate the perimeter of a rectangle. Take the length
// and width as inputs and use the formula:
// Perimeter = 2 * (length + width).

import java.util.Scanner;

class RectanglePerimeter{
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter length: ");
        double length = scan.nextDouble();

        System.out.print("Enter width: ");
        double width = scan.nextDouble();

        double perimeter = 2 * (length + width);

        System.out.println("Perimeter of Rectangle = " + perimeter);
    }
}