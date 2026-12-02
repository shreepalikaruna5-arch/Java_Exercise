/**
 * 20. **Logical Operators:** Accept two integer values and check whether:
    - Both numbers are positive.
    - At least one number is positive.
    - Both numbers are even.

 */
import java.util.Scanner;

class Logical_Operators {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first integer: ");
        int num1 = sc.nextInt();
        System.out.print("Enter the second integer: ");
        int num2 = sc.nextInt();

        boolean bothPositive = (num1 > 0) && (num2 > 0);
        boolean atLeastOnePositive = (num1 > 0) || (num2 > 0);
        boolean bothEven = (num1 % 2 == 0) && (num2 % 2 == 0);

        System.out.println("Both numbers are positive: " + bothPositive);
        System.out.println("At least one number is positive: " + atLeastOnePositive);
        System.out.println("Both numbers are even: " + bothEven);
    }
}