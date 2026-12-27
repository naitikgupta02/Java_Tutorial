// 13. Find power of a number.
import java.util.Scanner;
public class Power_of_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number :");
        int num=sc.nextInt();

        System.out.print("Enter a power for calculate :");
        int pow =sc.nextInt();

        int temp=1;
        for(int i=1;i<=pow;i++){

            temp=temp*num;
        }
        System.out.println("Power of number is :"+temp);
        sc.close();
    }
}
