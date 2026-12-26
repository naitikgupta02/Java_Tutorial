// Greatest of Three: Three numbers input lo aur greatest number find karo.
import java.util.Scanner;
public class Greatest_of_three {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number a :");
        int a=sc.nextInt();
        System.out.print("Enter number b :");
        int b=sc.nextInt();
        System.out.print("Enter number c :");
        int c= sc.nextInt();

       if(a==b && b==c) System.out.println("Numbers are equall ");
       else if(a>=b && a>=c) System.out.println("a is greater number");
       else if(b>=a && b>=c) System.out.println("b is greater number");
       else System.out.println("c is greter number");
      sc.close();
    }
}
