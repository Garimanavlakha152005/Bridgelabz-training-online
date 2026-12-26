
import java.util.Scanner;

class FactorsBelow100 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number below 100: ");
        int num = scan.nextInt();

        if (num > 0 && num < 100) {
            for (int i = 100; i >= 1; i--) {
                if (num % i == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Enter a positive number below 100");
        }

        scan.close();
    }
}
