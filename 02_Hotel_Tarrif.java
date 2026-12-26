import java.util.Scanner;

class Hotel_Tarrif{
    public static void main(String[] args){

        Scanner scan=new Scanner(System.in);

        System.out.println("Room Type(S/D/U): ");
        String roomType = scan.next();

        System.out.println("Nights: ");
        int nights=scan.nextInt();

        if(nights<1){
            System.out.println("Invalid Input !!!");
        }

        System.out.println("Peak Season:");
        boolean peakSeason=scan.nextBoolean();

        System.out.println("Weekend: ");
        boolean weekend=scan.nextBoolean();

        System.out.println("Breakfast: ");
        boolean breakfast=scan.nextBoolean();

        double roomCharge;
        double PeakSeasonCharge=0;
        double weekendCharge=0;
        double breakFastCharge=0;
        double TotalRoomChargePerNight;

        if(roomType.equals("S")){
            roomCharge=2500;
        }else if(roomType.equals("D")){
            roomCharge=4000;
        }else if(roomType.equals("U")){
            roomCharge=7000;
        }else{
            System.out.println("Invalid Room Type!!");
            return;
        }

        if(peakSeason){
            PeakSeasonCharge=0.25*roomCharge;
        }

        if(weekend){
            weekendCharge=500;
        }

        if(breakfast){
            breakFastCharge=350;
        }

        TotalRoomChargePerNight=roomCharge+PeakSeasonCharge+weekendCharge+breakFastCharge;

        double total=TotalRoomChargePerNight*nights;

        System.out.println("Nightly Rate: "+String.format("%.2f",TotalRoomChargePerNight));
        System.out.println("Complete Total: "+String.format("%.2f",total));

    }
}