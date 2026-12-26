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

        System.out.println("Is the first number the largest? " + (a >= b && a >= c));
        System.out.println("Is the second number the largest? " + (b >= a && b >= c));
        System.out.println("Is the third number the largest? " + (c >= a && c >= b));

        scan.close();
    }
}