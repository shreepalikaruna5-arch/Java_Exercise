/**
 * 35. **Digit Reversal:** Accept a three-digit number and reverse it using arithmetic operators only.

Example: Input = 123, Output = 321.

 */
import java.util.Scanner;
class Digit_Reversal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a three digit integer: ");
        int i = sc.nextInt();
        int reversed = (i % 10) * 100 + ((i / 10) % 10) * 10 + (i / 100);
        System.out.println("The reversed number is: " + reversed);
    }
}