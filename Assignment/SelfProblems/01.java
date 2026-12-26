// 1. Calculate Simple Interest
// Write a program to calculate simple interest using the formula:
// Simple Interest = (Principal * Rate * Time) / 100.
// Take Principal, Rate, and Time as inputs from the user.

import java.util.Scanner;

class SimpleInterest{
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Principal: ");
        double principal = scan.nextDouble();

        System.out.print("Enter Rate: ");
        double rate = scan.nextDouble();

        System.out.print("Enter Number of years: ");
        double time = scan.nextDouble();

        double simpleInterest = (principal * rate * time) / 100;

        System.out.println("Simple Interest = " + simpleInterest);
    }
}