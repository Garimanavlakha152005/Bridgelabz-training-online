import java.util.Scanner;

class Grade {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Physics marks: ");
        double phy = scan.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chem = scan.nextDouble();

        System.out.print("Enter Maths marks: ");
        double maths = scan.nextDouble();

        double avg = (phy + chem + maths) / 3;

        System.out.println("Average marks: " + avg);

        if (avg >= 80) {
            System.out.println("Grade: A");
            System.out.println("Remarks: Level 4");
        } else if (avg >= 70) {
            System.out.println("Grade: B");
            System.out.println("Remarks: Level 3");
        } else if (avg >= 60) {
            System.out.println("Grade: C");
            System.out.println("Remarks: Level 2");
        } else if (avg >= 50) {
            System.out.println("Grade: D");
            System.out.println("Remarks: Level 1");
        } else if (avg >= 40) {
            System.out.println("Grade: E");
            System.out.println("Remarks: Level 1-");
        } else {
            System.out.println("Grade: R");
            System.out.println("Remarks: Remedial");
        }

        scan.close();
    }
}