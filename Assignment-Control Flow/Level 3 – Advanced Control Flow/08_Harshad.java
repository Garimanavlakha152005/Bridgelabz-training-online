import java.util.Scanner;

class Harshad {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scan.nextInt();

        int temp = num;
        int sum = 0;

        if (num > 0) {
            while (temp != 0) {
                int digit = temp % 10;
                sum = sum + digit;
                temp = temp / 10;
            }

            if (num % sum == 0) {
                System.out.println(num + " is a Harshad Number");
            } else {
                System.out.println(num + " is not a Harshad Number");
            }
        } else {
            System.out.println("Enter a positive number.");
        }

        scan.close();
    }
}