
import java.util.Scanner;

class EmployeeBonus {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter salary: ");
        double salary = scan.nextDouble();

        System.out.print("Enter years of service: ");
        int year = scan.nextInt();

        double bonus = 0;

        if (year > 5) {
            bonus = salary * 5 / 100;
        }

        System.out.println("Bonus amount is: " + bonus);

        scan.close();
    }
}
