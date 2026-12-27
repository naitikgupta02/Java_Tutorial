// 14. Check prime number.
import java.util.Scanner;
public class Prime_number_check {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number :");
        int num=sc.nextInt();

        boolean isprime=num>1;
            for(int i=2;i<num;i++){
                if(num%i==0){
                    isprime=false;
                    break;
                System.out.println();
                }
            }

            if(isprime){
                System.out.println("Prime Number");
            }
            else{
                System.out.println("Not a prime number");
            }
           
            sc.close();

            }
        }

