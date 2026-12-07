/**
 * 33\. **Type Conversion:** Accept an integer from the user and convert it into:

- double
- float
- String

Display the converted values
 */
import java.util.Scanner;
class Type_Conversion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int input = sc.nextInt();
        double doubleValue = (double) input;
        float floatValue = (float) input;
        String stringValue = Integer.toString(input);
        System.out.println("Converted to double: " + doubleValue);
        System.out.println("Converted to float: " + floatValue);
        System.out.println("Converted to String: " + stringValue);
    }
}