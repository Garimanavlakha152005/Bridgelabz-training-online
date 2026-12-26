import java.util.Scanner;

class Thermostat{

    public static void main(String[] args){

        Scanner scan=new Scanner(System.in);
        System.out.println("Season(S/W): ");
        String season=scan.next();

        System.out.println("Room Temp: ");
        double temp=scan.nextDouble();

        String mode=" ";

        if(season.equals("S")){
            if(temp>28){
                mode="High Cool";
            }else if(temp>=23){
                mode="Eco Cool";
            }else{
                mode="Fan Only";
            }
        }else{
            if(temp>22){
                mode="Fan Only";
            }else if(temp>=16){
                mode="Eco Heat";
            }else{
                mode="High Heat";
            }
        }

        System.out.println("Season: "+season);
        System.out.println("mode: "+mode);
        }
    }
