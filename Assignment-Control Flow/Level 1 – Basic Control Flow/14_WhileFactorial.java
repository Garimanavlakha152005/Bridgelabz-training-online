import java.util.Scanner;

class WhileFactorial {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int n = scan.nextInt();

        if (n > 0) {
            int fact = 1;
            int i = 1;

            while (i <= n) {
                fact = fact * i;
                i++;
            }

            System.out.println("Factorial of " + n + " is " + fact);
        } else {
            System.out.println("Please enter a positive number.");
        }

        scan.close();
    }
}