// 3. Even Numbers — 1 se N tak even numbers print karo.
import java.util.Scanner;
public class Even_num_program {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number :");
        int num=sc.nextInt();
        for(int i=1;i<=num;i++){
            if(i%2==0){
                System.out.println(i);
            }
        }
        sc.close();
    }
}





