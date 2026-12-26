// 12. Print Fibonacci series.
import java.util.Scanner;
public class Febonacci_seriese {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter  a number :");
        int num=sc.nextInt();
        int a=1,b=0,c=0;
        for(int i=1;i<=num;i++){
            System.out.println(b);
            c=a+b;
            b=a;
            a=c;
        }
        sc.close();
    }
}
