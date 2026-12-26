// Divisible by Both: Check karo ki number 3 aur 5 dono se divisible hai ya nahi.
import java.util.Scanner;
public class Divisibility_check {
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter a number to check divisibility :");
    int num=sc.nextInt();

    if(num%5==0 && num%3==0) System.out.println("Number is divisible by 5 and 3");
    else if(num%5==0) System.out.println("Number is divisible by 5 but not 3");
    else if(num%3==0) System.out.println("Number is divisible by 3 but not 5");
    else System.out.println("Number is not dvisible by 5 and 3");
    sc.close();
   } 
}
