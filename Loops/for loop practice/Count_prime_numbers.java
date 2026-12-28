// 15. Print all prime numbers from 1 to N.
import java.util.Scanner;
public class Count_prime_numbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter a number :");
        int num=sc.nextInt();
        int count=0;

        System.out.println("Prime Number :");
        for(int i=2;i<=num;i++){
            boolean isprime =true;
            for(int j=2;j<i;j++){
                if(i%j==0){
                    isprime=false;
                    break;
                }
            }
            if(isprime){
                System.out.println(i +" ");
                count+=1;
            }
        }
        System.out.print("Total prime numbers :"+count);
        sc.close();
    }
    
}
