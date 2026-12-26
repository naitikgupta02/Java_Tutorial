// Grade Calculator: Marks ke according grade print karo.
// - 90–100 = A+
// - 80–89 = A
// - 70–79 = B
// - 60–69 = C
// - 40–59 = D
// - Below 40 = Fail
import java.util.Scanner;
public class Grade_calculate {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your marks to check grade :");

        int marks=sc.nextInt();
        if(marks>=0){
            if(marks>=90 && marks<=100) System.out.println("A+ grade");
            else if(marks>=80 && marks<=89) System.out.println("A grade");
            else if(marks>=70 && marks<=79) System.out.println("B grade");
            else if(marks>=60 && marks<=69) System.out.println("C grade");
            else if(marks>=40 && marks<=59) System.out.println("D grade");
            else if(marks<40) System.out.println("Fail");
            else System.out.println("Invalid input");
        }
        else{ 
            System.out.println("Invalid input");
        }
        sc.close();
    }
    
}
