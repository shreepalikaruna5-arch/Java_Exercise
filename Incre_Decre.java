/**
 * 18. **Increment and Decrement:** Accept an integer and demonstrate the results of:
    - `a++`
    - `++a`
    - `a--`
    - `--a`
 */
import java.util.Scanner;
class Incre_Decre{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int a = sc.nextInt();
        System.out.println("Original value: " + a);
        System.out.println("Post-increment (a++): " + (a++));
        System.out.println("Value after post-increment: " + a);
        System.out.println("Pre-increment (++a): " + (++a));
        System.out.println("Value after pre-increment: " + a);
        System.out.println("Post-decrement (a--): " + (a--));
        System.out.println("Value after post-decrement: " + a);
        System.out.println("Pre-decrement (--a): " + (--a));
        System.out.println("Value after pre-decrement: " + a);
    }
}