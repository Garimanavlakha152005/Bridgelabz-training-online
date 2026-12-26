import java.util.Scanner;

class FactorsWhile2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number below 100: ");
        int num = scan.nextInt();

        if (num > 0 && num < 100) {
            int i = num - 1;

            while (i > 1) {
                if (num % i == 0) {
                    System.out.println(i);
                }

                i--;
            }
        } else {
            System.out.println("Enter a positive number below 100.");
        }

        scan.close();
    }
}