// 11. Electricity Bill: Units ke according bill calculate karo:
// - First 100 units = ₹5/unit
// - Next 100 units = ₹7/unit
// - Above 200 units = ₹10/unit

import java.util.Scanner;
public class Electricity_bill_cal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter bijli bill units :");
        int units=sc.nextInt();
        int bill,midle_units,midle_units2,total_bill;
        if(units>=0){
            if(units<=100){
                total_bill=units*5;
                System.out.println("Total bill :"+total_bill);
            }
            else if(units<=200){
                midle_units=units-100;
                bill=100*5;
                total_bill=bill+(midle_units*7);
                System.out.println("Total billn :"+total_bill);

            }
            else if(units>200){
                midle_units2=units-200;
                midle_units=100*7;
                bill=100*5;
                total_bill=midle_units+bill+(midle_units2*10);
                System.out.println("Total bill :"+total_bill);

            }
        }
        else{
            System.out.println("Invalid input");
        }
        
    
    sc.close();
    }
}
