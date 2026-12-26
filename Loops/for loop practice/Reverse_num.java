// Reverse Counting — N se 1 tak print karo.
import java.util.Scanner;
public class Reverse_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number :");
        int num=sc.nextInt();

        for(int i=num;i>=1;i--){
            System.out.println(i);
        }
        sc.close();
    }

}
