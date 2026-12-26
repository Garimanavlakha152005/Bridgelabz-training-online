import java.util.Scanner;

class FactorsFor {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int num = scan.nextInt();

        if (num > 0) {
            for (int i = 1; i < num; i++) {
                if (num % i == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Enter a positive number.");
        }

        scan.close();
    }
}