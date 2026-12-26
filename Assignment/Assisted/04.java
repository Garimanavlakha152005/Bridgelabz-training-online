// 4. Area of a Circle
// Write a program to calculate the area of a circle. Take the radius as input
// and use the formula:
// Area = π * radius^2.

import java.util.Scanner;

class CircleArea {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double radius = scan.nextDouble();

        double area = Math.PI * radius * radius;

        System.out.println("Area of Circle = " +  String.format("%.2f",area));
    }
}