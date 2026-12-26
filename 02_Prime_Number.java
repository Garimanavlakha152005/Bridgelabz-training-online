import java.util.Scanner;

class Prime{

    public static void main(String[] args){

        Scanner scan=new Scanner(System.in);

        System.out.println("Lower Bound: ");
        int lowerBound=scan.nextInt();

        System.out.println("Upper Bound: ");
        int UpperBound=scan.nextInt();

        if(UpperBound<=lowerBound){
            System.out.println("Invalid Input");
            return;
        }

        int[] PrimeNumbers = new int[UpperBound-lowerBound];


        int index=0;
        int prime_count=0;

        for(int i=lowerBound;i<=UpperBound;i++){

            boolean isPrime=true;

            for(int j=2;j<i;j++){
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if(isPrime==true){
                PrimeNumbers[index] = i;
                index++;
                prime_count++;
            }
        }

        System.out.println("Prime Numbers in This range are: ");
        for(int i=0;i<prime_count;i++){
            System.out.print(PrimeNumbers[i]+" ");
        }
    }
}