/**
 * 19. **Comparison:** Accept two numbers and display the results of the following comparisons:
    - First number greater than second
    - First number less than second
    - Both numbers equal
    - Both numbers not equal

 */
import java.util.Scanner;
class Comparison {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the second number: ");
        int num2 = sc.nextInt();

        System.out.println("Is " + num1 + " greater than " + num2 + "? " + (num1 > num2));
        System.out.println("Is " + num1 + " less than " + num2 + "? " + (num1 < num2));
        System.out.println("Are " + num1 + " and " + num2 + " equal? " + (num1 == num2));
        System.out.println("Are " + num1 + " and " + num2 + " not equal? " + (num1 != num2));
    }
}