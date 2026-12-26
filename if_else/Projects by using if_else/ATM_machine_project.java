import java.util.Scanner;
public class ATM_machine_project {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter balance amount :");
        int balance=sc.nextInt();

        System.out.print("Enter withdraw amount :");
        int withdrawal_amount=sc.nextInt();

        if(withdrawal_amount<0 || balance<0){
            System.out.println("Invalid input");
        }
        else if(withdrawal_amount>balance){
            System.out.println("Insufficient balance");
        }
        else if(withdrawal_amount==0){
            System.out.println("Inter a valid amount");
    }
     else{
            balance-=withdrawal_amount;
            System.out.println("Withdrawal amount is :"+withdrawal_amount);
            System.out.println("Remaining balance :"+balance);
        }
    sc.close();
}
}
