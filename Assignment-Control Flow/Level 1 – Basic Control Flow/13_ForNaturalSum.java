import java.util.Scanner;

class ForNaturalSum {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int n = scan.nextInt();

        if (n > 0) {
            int sum1 = 0;

            for (int i = 1; i <= n; i++) {
                sum1 = sum1 + i;
            }

            int sum2 = n * (n + 1) / 2;

            System.out.println("Sum using for loop: " + sum1);
            System.out.println("Sum using formula: " + sum2);

            if (sum1 == sum2) {
                System.out.println("Both results are correct.");
            } else {
                System.out.println("Both results are not equal.");
            }
        } else {
            System.out.println("The number is not a natural number.");
        }

        scan.close();
    }
}