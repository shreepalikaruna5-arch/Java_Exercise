/**
 * 25. **Bank Account Calculator**

    Accept the initial bank balance, deposited amount, and withdrawn amount. Calculate and display the final balance.
 */
import java.util.Scanner;
class Bank_Account_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter initial bank balance: ");
        double initialBalance = sc.nextDouble();
        System.out.print("Enter deposited amount: ");
        double depositedAmount = sc.nextDouble();
        System.out.print("Enter withdrawn amount: ");
        double withdrawnAmount = sc.nextDouble();

        double finalBalance = initialBalance + depositedAmount - withdrawnAmount;
        System.out.println("Final bank balance: Rs. " + finalBalance);
    }
}