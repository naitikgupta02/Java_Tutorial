// Character Checker: Ek character input lo aur check karo ki vowel hai ya consonan.
import java.util.Scanner;
public class Vowel_check {
 public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter character to check vowel or not :");
    char ch=sc.next().toLowerCase().charAt(0);
    
    // String vowels = "aeiou";
    // if(vowels.contains(String.valueOf(ch)))
         if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') System.out.println("vowel");
         else if(ch>='a' && ch<='z') System.out.println("Consonent");
         else System.out.println("Enter only valid input");
    sc.close();
 }
    
}
