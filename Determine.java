//17. **Positive, Negative, or Zero:** Accept a number and determine whether it is positive, negative, or zero using relational operators.
import java.util.Scanner;
class Determine{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if(n > 0){
            System.out.println(n + " is a positive.");
        } else if(n < 0){
            System.out.println(n + " is a negative.");
        } else {
            System.out.println("The number is zero.");
        }
    }
}