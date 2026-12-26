// Divisible by 5: Check karo ki given number 5 se divisible hai ya nahi.
import java.util.Scanner;
public class Divisible_check {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number to check 5 divisibility :");
        int num=sc.nextInt();

        if(num%5==0) System.out.print("divisible by 5");
        else System.out.println("Not divisible by 5");

        sc.close();
    }
}
