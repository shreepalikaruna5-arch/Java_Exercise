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
        System.out.println("Value of a++ " + a++);
        System.out.println("Value of ++a " + ++a);
        System.out.println("Value of a-- " + a--);
        System.out.println("Value of --a " + --a);
    }
}