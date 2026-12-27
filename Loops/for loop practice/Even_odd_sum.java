import java.util.Scanner;
public class Even_odd_sum{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number :");
        int num=sc.nextInt();
        int Even=0,odd=0;
        for(int i=1;i<=num;i++){
            if(i%2==0){
                Even+=i;
            }
            else{
                odd+=i;
            }
        }
        System.out.println("Sum of even number is :"+Even);
        System.out.println("Sum of odd number is :"+odd);
    sc.close();
    }

}
