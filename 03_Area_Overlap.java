import java.util.Scanner;
class RectangleChecker{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);

        System.out.println("Give Co-ordinates of zone 1: ");
        System.out.println("x1,y1: ");
        double z1x1=scan.nextDouble();
        double z1y1=scan.nextDouble();

        System.out.println("x2,y2: ");
        double z1x2=scan.nextDouble();
        double z1y2=scan.nextDouble();

        System.out.println("Give Co-ordinates of zone 2: ");
        System.out.println("x1,y1: ");
        double z2x1=scan.nextDouble();
        double z2y1=scan.nextDouble();

        System.out.println("x2,y2: ");
        double z2x2=scan.nextDouble();
        double z2y2=scan.nextDouble();

        double overlapWidth=Math.min(z1x2,z2x2)+Math.max(z1x1,z2x1);
        double overlapHeight=Math.min(z1y2,z2y2)-Math.max(z1y1,z2y1);

        String overlapSuccess="";
        if(overlapHeight>0 && overlapWidth>0){
            overlapSuccess="Yes";
            System.out.println("Overlap: "+overlapSuccess);
            double overlapArea=overlapHeight*overlapWidth;
            System.out.println("OverLap Area: "+overlapArea);
        }else{
            overlapSuccess="No";
            System.out.println("Overlap: "+overlapSuccess);
        }
    }
}