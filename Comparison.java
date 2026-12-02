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
        int a = sc.nextInt();
        System.out.print("Enter the second number: ");
        int b = sc.nextInt();
        System.out.println("Is " + a + " greater than " + b+ "? " + (a > b));
        System.out.println("Is " + a + " less than " + b + "? " + (a < b));
        System.out.println("Are " + a + " and " + b + " equal? " + (a == b));
        System.out.println("Are " + a + " and " +b+ " not equal? " + (a != b));
    }
}