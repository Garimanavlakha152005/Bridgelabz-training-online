// 2. Add Two Numbers
// Write a program that takes two numbers as input from the user and prints
// their sum.(in java, like how i write)

import java.util.Scanner;

class AddNumbers {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = scan.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = scan.nextDouble();

        double sum = num1 + num2;

        System.out.println("Sum = " + sum);
    }
}