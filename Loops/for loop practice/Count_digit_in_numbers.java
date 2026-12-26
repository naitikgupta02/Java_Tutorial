// 9. Count digits in a number.
import java.util.Scanner;
public class Count_digit_in_numbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number :");
       int num=sc.nextInt();
       int count=0;
       for(int i=num;i!=0;i/=10){
        count+=1;
       }
       if(num==0) count+=1;
       System.out.println("Total digit in number :"+count);
       sc.close();
    }
}
