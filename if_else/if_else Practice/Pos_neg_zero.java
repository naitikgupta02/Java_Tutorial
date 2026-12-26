 // Positive, Negative or Zero: User se ek number input lo aur check karo ki number positive, negative ya zero hai.
import java.util.Scanner;
public class Pos_neg_zero{
    public static void main(String args[]){

    Scanner sc=new Scanner(System.in);

     System.out.print("Enter a number :");
    int num=sc.nextInt();
    
    if(num>0){
        System.out.println("Number is positive");
    }
    else if(num<0){
        System.out.println("Number is negative number");
    }
    else{
        System.out.println("Zero number");
    }
    sc.close();
    }
}

