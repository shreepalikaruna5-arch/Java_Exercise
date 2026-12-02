/**
 * 22. **Electricity Bill Calculator**

    Ask the user to enter the number of electricity units consumed.
     Calculate the bill using the following rates:

    \| Units consumed | Rate per unit |\
    \|---|---:|\
    \| First 20 units | Rs. 5 |\
    \| Next 30 units | Rs. 7 |\
    \| Remaining units | Rs. 10 |

    For this exercise, assume a flat progressive rate calculation without additional charges.
 */
import java.util.Scanner;
class Electricity_Bill_Calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of electricity units consumed: ");
        int units = sc.nextInt();
        double billAmount = 0;

        if (units <= 20) {
            billAmount = units * 5;
        } else if (units <= 50) {
            billAmount = (20 * 5) + ((units - 20) * 7);
        } else {
            billAmount = (20 * 5) + (30 * 7) + ((units - 50) * 10);
        }

        System.out.println("Total electricity bill: Rs. " + billAmount);
    }
}