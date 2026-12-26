import java.util.Scanner;

class Abundant {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scan.nextInt();

        int sum = 0;

        if (num > 0) {
            for (int i = 1; i < num; i++) {
                if (num % i == 0) {
                    sum = sum + i;
                }
            }

            if (sum > num) {
                System.out.println(num + " is an Abundant Number");
            } else {
                System.out.println(num + " is not an Abundant Number");
            }
        } else {
            System.out.println("Enter a positive number.");
        }

        scan.close();
    }
}