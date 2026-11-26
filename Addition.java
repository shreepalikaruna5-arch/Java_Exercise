//9. **Addition of Two Numbers:** Accept two numbers from the user and display their sum.

import java.util.Scanner;
class Addition {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int a = sn.nextInt();

        System.out.print("Enter another number: ");
        int b = sn.nextInt();

        int sum = a + b;
        System.out.println("The sum of two numbers is " + sum);
    }
}
