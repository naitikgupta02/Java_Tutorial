// 6. Sum of Natural Numbers — 1 se N tak ka sum nikalo.
import java.util.Scanner;
public class Sum_of_natural_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number :");
        int num=sc.nextInt();
        int sum=0;
        for(int i=1;i<=num;i++){
            sum+=i;
        }
        System.out.println("Sum of n numbers is :"+sum);
        sc.close();
    }

}
