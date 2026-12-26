// 11. Check palindrome number.
import java.util.Scanner;
public class Palindrome_check {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number :");
        int num=sc.nextInt();
        int rem=0;
        long rev=0;

        for(int i=num;i>0;i/=10){
            rem=i%10;
            rev=(rev*10)+rem;
        }
        System.out.println("Reverse number is :"+rev);

        if(num>=0 && rev==num){
            System.out.println("Number is palindrome number");
        }
        else{
            System.out.println("Number is not a palindrome number");
            }
        sc.close();
    }
}
