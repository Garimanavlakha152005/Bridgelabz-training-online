import java.util.Scanner;

class LeapYear2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = scan.nextInt();

        if (year >= 1582 && (year % 400 == 0 ||
            (year % 4 == 0 && year % 100 != 0))) {

            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        scan.close();
    }
}