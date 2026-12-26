// Voting Eligibility: User ki age input lo. Agar age 18 ya usse zyada hai toh eligible, otherwise not eligible.
import java.util.Scanner;
public class Check_voting_ele {
    public static void main(String args []){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your age :");
        int age =sc.nextInt();
        if(age>=0 && age<18){
            System.out.println("You are not eligible for voting");
        }
        else if(age>=18 && age<=144){
            System.out.println("You are eligible for voting");
        }
        else{
            System.out.println("Invalid input");
        }
        sc.close();
    }
}
