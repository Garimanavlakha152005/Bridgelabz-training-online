import java.util.Scanner;

class ForCountdown {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter countdown number: ");
        int num = scan.nextInt();

        for (int i = num; i >= 1; i--) {
            System.out.println(i);
        }

        System.out.println("Countdown completed!");

        scan.close();
    }
}