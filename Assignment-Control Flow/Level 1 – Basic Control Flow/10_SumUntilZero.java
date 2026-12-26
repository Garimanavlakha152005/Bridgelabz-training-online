import java.util.Scanner;

class SumUntilZero {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double total = 0;

        System.out.print("Enter a number (0 to stop): ");
        double num = scan.nextDouble();

        while (num != 0) {
            total = total + num;

            System.out.print("Enter another number (0 to stop): ");
            num = scan.nextDouble();
        }

        System.out.println("Total sum is: " + total);

        scan.close();
    }
}