// Leap Year: User se year input lo aur check karo ki leap year hai ya nahi.
import java.util.Scanner;
public class Leap_year_check {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.print("Enter year for check leap or not :");

        int year=sc.nextInt();
        if(year>=1000 && year<=9999){
                if(year%400==0) System.out.println("This year is a Leap year");
                else if(year%100==0) System.out.println("This year is not a leap year");
                else if(year%4==0) System.out.println("This year is a leap year ");
                else System.out.println("This years not a leap year");
        }
        else{
            System.out.println("Invalid year");
        }
        sc.close();
    }
}
