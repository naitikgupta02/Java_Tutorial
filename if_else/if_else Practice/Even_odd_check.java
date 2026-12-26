// Even or Odd: Check karo ki given number even hai ya odd.
import java.util.Scanner;
public class Even_odd_check {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number :");
        int num=sc.nextInt();
        if(num%2==0){
            System.out.println("Even number");
        }
        else{
            System.out.println("Odd number");
        }
        sc.close();

    }
}
