import java.util.Scanner;

class Friends {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Amar's age: ");
        int a1 = scan.nextInt();

        System.out.print("Enter Amar's height: ");
        double h1 = scan.nextDouble();

        System.out.print("Enter Akbar's age: ");
        int a2 = scan.nextInt();

        System.out.print("Enter Akbar's height: ");
        double h2 = scan.nextDouble();

        System.out.print("Enter Anthony's age: ");
        int a3 = scan.nextInt();

        System.out.print("Enter Anthony's height: ");
        double h3 = scan.nextDouble();

        if (a1 <= a2 && a1 <= a3) {
            System.out.println("Youngest friend: Amar");
        } else if (a2 <= a1 && a2 <= a3) {
            System.out.println("Youngest friend: Akbar");
        } else {
            System.out.println("Youngest friend: Anthony");
        }

        if (h1 >= h2 && h1 >= h3) {
            System.out.println("Tallest friend: Amar");
        } else if (h2 >= h1 && h2 >= h3) {
            System.out.println("Tallest friend: Akbar");
        } else {
            System.out.println("Tallest friend: Anthony");
        }

        scan.close();
    }
}