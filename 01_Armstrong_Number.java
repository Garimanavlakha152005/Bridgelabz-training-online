import java.util.Scanner;

class Armstrong{
    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Number: ");
        int num=scan.nextInt();
        int first_backup=num;
        int second_backup=num;

        int sum=0;
        int lastDigit;

        int number_of_digit=0;

        while(first_backup>0){
            lastDigit=first_backup%10;
            number_of_digit++;
            first_backup=(first_backup-lastDigit)/10;

        }


        while(num>0){
            lastDigit=num%10;
            sum=sum+ (int)Math.pow(lastDigit,number_of_digit);

            num=(num-lastDigit)/10;
        }
        System.out.println("Armstrong Sum: "+sum);

        if(sum==second_backup){
            System.out.println("Number is an Armstrong Number");
        }else{
            System.out.println("Not a Armstrong Number");
        }

    }
}