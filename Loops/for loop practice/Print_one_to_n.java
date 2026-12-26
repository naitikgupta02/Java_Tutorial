// Print 1 to N — User se N lo aur 1 se N tak print karo.
import java.util.Scanner;
class Print_one_to_n{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number :");
        int num=sc.nextInt();
        for(int i=1;i<=num;i++){
            System.out.println(i);
        }
        sc.close();
    }
}