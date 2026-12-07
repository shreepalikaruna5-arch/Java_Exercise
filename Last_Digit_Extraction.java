/**
 * 34. **Last Digit Extraction:** Accept a three-digit integer and extract its last digit using the modulus operator.

 */
import java.util.Scanner;
class Last_Digit_Extraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a three digit integer: ");
        int i = sc.nextInt();
        int last_digit = i % 10;
        System.out.println("The last digit is: " + last_digit);
    }
}