import java.util.Scanner;
public class Flight_ticket_booking_system {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("<================Flight Ticket Booking===============>\n");
        System.out.println("Class Names :");
        System.out.println("1.Economy");
        System.out.println("2.Business");
        System.out.println("3.First class\n");

        int economy=5000, business=12000, first_class=25000;
        double disc_amount=0;

        System.out.print("Enter your class name(1,2,3) :");
        int tra_class=sc.nextInt();

        System.out.print("Enter your age :");
        int age =sc.nextInt();
        System.out.println(" ");

        if(age>0 && age<=144){
            if(tra_class==1){
                if(age<2) {
                    System.out.println("You are eligible for 90% discount");
                    disc_amount=economy-(economy*0.9);
                    System.out.println("Ticket price :"+economy);
                    System.out.println("After discount ticket price is :"+(disc_amount));
                }
                else if(age>=2 && age<13){
                    System.out.println("You are eligible for 50% discount");
                    disc_amount=economy-(economy*0.5);
                    System.out.println("Ticket price :"+economy);
                    System.out.println("After discount ticket price is :"+(disc_amount));
                }
                else if(age>=13 && age<=59){
                    System.out.println("You are not eligible for discount");
                    System.out.println("Ticket price :"+economy);
                }
                else{
                    System.out.println("You are eligible for 20% discount");
                    disc_amount=economy-(economy*0.2);
                    System.out.println("Ticket price :"+economy);
                    System.out.println("After discount ticket price is :"+(disc_amount));
                }
            }
            else if(tra_class==2){
                if(age<2) {
                    System.out.println("You are eligible for 90% discount");
                    disc_amount=business-(business*0.9);
                    System.out.println("Ticket price :"+business);
                    System.out.println("After discount ticket price is :"+(disc_amount));
                }
                else if(age>=2 && age<13){
                    System.out.println("You are eligible for 50% discount");
                    disc_amount=business-(business*0.5);
                    System.out.println("Ticket price :"+business);
                    System.out.println("After discount ticket price is :"+(disc_amount));
                }
                else if(age>=13 && age<=59){
                    System.out.println("You are not eligible for discount");
                    System.out.println("Ticket price :"+business);
                }
                else{
                    System.out.println("You are eligible for 20% discount");
                    disc_amount=business-(business*0.2);
                    System.out.println("Ticket price :"+business);
                    System.out.println("After discount ticket price is :"+(disc_amount));
                }
            }
            
            else if(tra_class==3){
                if(age<2) {
                    System.out.println("You are eligible for 90% discount");
                    disc_amount=first_class-(first_class*0.9);
                    System.out.println("Ticket price :"+first_class);
                    System.out.println("After discount ticket price is :"+(disc_amount));
                }
                else if(age>=2 && age<13){
                    System.out.println("You are eligible for 50% discount");
                    disc_amount=first_class-(first_class*0.5);
                    System.out.println("Ticket price :"+first_class);
                    System.out.println("After discount ticket price is :"+(disc_amount));
                }
                else if(age>=13 && age<=59){
                    System.out.println("You are not eligible for discount");
                    System.out.println("Ticket price :"+first_class);
                }
                else{
                    System.out.println("You are eligible for 20% discount");
                    disc_amount=first_class-(first_class*0.2);
                    System.out.println("Ticket price :"+first_class);
                    System.out.println("After discount ticket price is :"+(disc_amount));
                }
            }
            else{
                System.out.println("No class found Please enter correct class");
             }
            System.out.print("");
            }
        else{
            System.out.println("Invalid Age please enter correct age");
            }
        System.out.print(" ");

        sc.close();
    }
}
