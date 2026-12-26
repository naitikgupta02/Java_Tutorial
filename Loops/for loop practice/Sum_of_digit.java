// 10. Find sum of digits.
import java.util.Scanner;
public class Sum_of_digit {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number :");
        int num=sc.nextInt();
        int sum=0,rem=0;

        for(int i=num;i!=0;i/=10){
            rem=Math.abs(i%10);
            sum+=rem;
        }
        System.out.println("Sum of digit is :"+sum);
        sc.close();
    }

}
