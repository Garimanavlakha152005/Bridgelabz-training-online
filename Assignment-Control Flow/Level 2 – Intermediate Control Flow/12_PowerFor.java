import java.util.Scanner;

class PowerFor {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = scan.nextInt();

        System.out.print("Enter power: ");
        int power = scan.nextInt();

        if (num > 0 && power > 0) {
            int result = 1;

            for (int i = 1; i <= power; i++) {
                result = result * num;
            }

            System.out.println("Answer: " + result);
        } else {
            System.out.println("Enter positive numbers.");
        }

        scan.close();
    }
}