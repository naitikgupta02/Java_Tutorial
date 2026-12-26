// Greater Number: Do numbers input lo aur batao kaunsa number greater hai. Agar dono equal hain toh equal print karo.
import java.util.Scanner;
public class Check_greater_num {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number a :");
        int a=sc.nextInt();
        System.out.print("Enter number b :");
        int b=sc.nextInt();
        if(a>b) System.out.println( a+" is greater than "+b);
        else if(b>a) System.out.println( b+ " is greater than "+a);
        else System.out.println("Both numbers are equall");

        sc.close();
    }


}

