import java.util.Scanner;

class PowerWhile {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scan.nextInt();

        System.out.print("Enter power: ");
        int power = scan.nextInt();

        if (num > 0 && power > 0) {
            int result = 1;
            int i = 0;

            while (i < power) {
                result = result * num;
                i++;
            }

            System.out.println("Answer: " + result);
        } else {
            System.out.println("Enter positive numbers.");
        }

        scan.close();
    }
}