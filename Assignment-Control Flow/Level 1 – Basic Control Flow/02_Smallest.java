import java.util.Scanner;

class Smallest {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = scan.nextInt();

        System.out.print("Enter second number: ");
        int b = scan.nextInt();

        System.out.print("Enter third number: ");
        int c = scan.nextInt();

        if (a <= b && a <= c) {
            System.out.println("First number is the smallest");
        } else {
            System.out.println("First number is not the smallest");
        }

        scan.close();
    }
}