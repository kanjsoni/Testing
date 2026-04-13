import java.util.*;

public class ParkingCharge {
    public static void main(String[] args) {
    Scanner in = new Scanner(System.in);
    int hours = in.nextInt();
    System.out.print("Charge ="+ charge(hours));
    } 

    public static double charge(int hours){
        double chargeCost =0;
        if (hours < 2){
            chargeCost = hours*100;
        }else if(hours < 5) {
                chargeCost = 2*100 + (hours-2)*50;
            }else{
                chargeCost = 2*100 + (hours-2)*50 - (hours- 7)*20;
            }
        
        return chargeCost;
    }
}
