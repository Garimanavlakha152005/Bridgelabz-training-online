import java.util.Scanner;

class QuadraticEquation{

    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);

        System.out.print("Enter coefficients a, b, and c: ");

        double a = scan.nextDouble();
        double b = scan.nextDouble();
        double c = scan.nextDouble();

        double discriminant= (b*b)-(4*a*c);

        System.out.println("Discriminant: "+discriminant);

        String result="";

        double root1;
        double root2;

        if(discriminant<0){
            result="Complex (No RealRoots)";
            System.out.println("Nature: " + result);
        }else {
            if(discriminant>0){
                result="two roots";
            }else{
                result="one repeated root";
            }
            root1= (-b+Math.sqrt(discriminant))/(2*a);
            root2= (-b-Math.sqrt(discriminant))/(2*a);

            System.out.println("Nature: "+result);
            System.out.println("Root1: "+root1);
            System.out.println("Root2: "+root2);
        }

        }
    }
