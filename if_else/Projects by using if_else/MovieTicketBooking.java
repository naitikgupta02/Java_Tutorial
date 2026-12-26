import java.util.Scanner;
public class MovieTicketBooking {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your age :");
        int age=sc.nextInt();
        if(age>0 &&age<=144){

            if(age<5){
                System.out.println("Free Ticket");
            }
            else if(age>=5 && age<=12){
                System.out.println("Ticket price is 100 rupees");
            }
            else if(age>=13 && age<=59){
                System.out.println("Ticket price is 200 rupees");
            }
            else{
                System.out.println("Ticket price is 120 rupees");
            }
        }

        else{
            System.out.println("Invalid input");
            }
            sc.close();
            
        }
}


