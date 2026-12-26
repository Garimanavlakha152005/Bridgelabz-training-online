import java.util.Scanner;

class Armstrong {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scan.nextInt();

        int original = num;
        int temp = num;
        int sum = 0;

        if (num >= 0) {
            while (temp != 0) {
                int digit = temp % 10;
                sum = sum + digit * digit * digit;
                temp = temp / 10;
            }

            if (sum == original) {
                System.out.println(original + " is an Armstrong Number");
            } else {
                System.out.println(original + " is not an Armstrong Number");
            }
        } else {
            System.out.println("Enter a positive number.");
        }

        scan.close();
    }
}