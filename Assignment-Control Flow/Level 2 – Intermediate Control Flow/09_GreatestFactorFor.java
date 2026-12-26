import java.util.Scanner;

class GreatestFactorFor {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int num = scan.nextInt();

        if (num > 0) {
            int greatestFactor = 1;

            for (int i = num - 1; i >= 1; i--) {
                if (num % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }

            System.out.println("Greatest factor: " + greatestFactor);
        } else {
            System.out.println("Enter a positive number.");
        }

        scan.close();
    }
}