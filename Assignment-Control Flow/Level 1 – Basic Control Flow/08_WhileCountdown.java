import java.util.Scanner;

class WhileCountdown {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter countdown number: ");
        int num = scan.nextInt();

        while (num >= 1) {
            System.out.println(num);
            num--;
        }

        System.out.println("Countdown completed!");

        scan.close();
    }
}
