import java.util.Scanner;

class SumUntilNegative {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        double total = 0;

        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double num = scan.nextDouble();

            if (num <= 0) {
                break;
            }

            total = total + num;
        }

        System.out.println("Total sum is: " + total);

        scan.close();
    }
}
