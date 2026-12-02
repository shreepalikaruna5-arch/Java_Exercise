//17. **Positive, Negative, or Zero:** Accept a number and determine whether it is positive, negative, or zero using relational operators.
import java.util.Scanner;
class Determine{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        if(num > 0){
            System.out.println(num + " is positive.");
        } else if(num < 0){
            System.out.println(num + " is negative.");
        } else {
            System.out.println("The number is zero.");
        }
    }
}