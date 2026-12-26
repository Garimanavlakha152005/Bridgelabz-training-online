import java.util.Scanner;
class pyramid{

    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);
        System.out.println("Enter height: ");
        int rows=scan.nextInt();

        for(int i=0;i<rows;i++){
            for(int j=0;j<2*rows;j++){

                if(j>=(rows-i-1) && j<=(rows-1+i)){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println("\n");
        }

    }
}