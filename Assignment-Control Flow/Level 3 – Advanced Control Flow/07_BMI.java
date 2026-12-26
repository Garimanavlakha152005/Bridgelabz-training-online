import java.util.Scanner;

class BMI {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter weight in kg: ");
        double weight = scan.nextDouble();

        System.out.print("Enter height in cm: ");
        double height = scan.nextDouble();

        if (weight > 0 && height > 0) {
            height = height / 100;

            double bmi = weight / (height * height);

            System.out.println("BMI: " + bmi);
        } else {
            System.out.println("Enter valid weight and height.");
        }

        scan.close();
    }
}