import java.util.Scanner;

class Largest {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = scan.nextInt();

        System.out.print("Enter second number: ");
        int b = scan.nextInt();

        System.out.print("Enter third number: ");
        int c = scan.nextInt();

        if (a >= b && a >= c) {
            System.out.println("First number is the largest");
        }

        if (b >= a && b >= c) {
            System.out.println("Second number is the largest");
        }

        if (c >= a && c >= b) {
            System.out.println("Third number is the largest");
        }

        scan.close();
    }
}