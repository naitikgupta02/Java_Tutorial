// 5. Multiplication Table — User ke number ka table 1 se 10 tak print karo.
import java.util.Scanner;
public class Multiplication_table {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number :");
        int num=sc.nextInt();
        System.out.println("Table of :"+num);
        for(int i=1;i<=10;i++){
            System.out.println(i+"x"+num+"="+(i*num));
        }
        sc.close();
    }
}










// 15. Print all prime numbers from 1 to N.
// 16. Find sum of even and odd numbers separately.
// 17. Print star patterns using nested for loops.
// 18. Print number patterns using nested for loops.