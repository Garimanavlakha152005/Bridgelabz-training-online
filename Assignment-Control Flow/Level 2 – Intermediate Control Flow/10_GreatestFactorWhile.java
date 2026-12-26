import java.util.Scanner;

class GreatestFactorWhile {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int num = scan.nextInt();

        if (num > 0) {
            int greatestFactor = 1;
            int i = num - 1;

            while (i >= 1) {
                if (num % i == 0) {
                    greatestFactor = i;
                    break;
                }

                i--;
            }

            System.out.println("Greatest factor: " + greatestFactor);
        } else {
            System.out.println("Enter a positive number.");
        }

        scan.close();
    }
}