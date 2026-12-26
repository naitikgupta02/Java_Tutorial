import java.util.Scanner;
public class Calculator_project {
    public static void main(String[] args) {
        System.out.println("<==================Calculator===================>");
        System.out.println("<==============Performed Operations==============>");

        System.out.println("            1. Addition(+) ");
        System.out.println("            2. Subtraction(-) ");
        System.out.println("            3. Multiplication(*) ");
        System.out.println("            4. Division(/) ");
        System.out.println("            5. Modulous(%) ");

        System.out.println("<==============================================>");
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter Number a :");
        int a=sc.nextInt();

        System.out.print("Enter Number b :");
        int b=sc.nextInt();

        System.out.print("Enter operator(+, -, *, /, %) :");
        char ch=sc.next().charAt(0);
        System.out.println("<==============================================>\n");

        if(ch=='+'){
            System.out.println("Sum of a and b is :"+(a+b));
        }
        else if(ch=='-'){
            System.out.println("Subtraction of a and b is :"+(a-b));
        }
        else if(ch=='*'){
            System.out.println("Multiplication of a and b is :"+(a*b));
        }
        else if(ch=='/'){
            if(b!=0){
            System.out.println("Division of a and b is :"+((double)a/b));
            }
            else{
                System.out.println("Cannot calculate division when b is zero");
            }

        }
        else if(ch=='%'){
            if(b!=0){
            System.out.println("Remainder of a and b is :"+(a%b));
            }
            else{
                System.out.println("Cannot calculate remainder when b is  zero");
            }

        }
        else{
            System.out.println("Invalid operator");
        }
        sc.close();
    }
}