import java.util.Scanner;

class ForFactorial {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int n = scan.nextInt();

        if (n > 0) {
            int fact = 1;

            for (int i = 1; i <= n; i++) {
                fact = fact * i;
            }

            System.out.println("Factorial of " + n + " is " + fact);
        } else {
            System.out.println("Please enter a positive number.");
        }

        scan.close();
    }
}