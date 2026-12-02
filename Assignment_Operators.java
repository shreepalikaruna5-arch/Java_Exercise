/**
 * 21. **Assignment Operators:** Declare an integer variable with an initial value of 20. 
 * Perform the following operations and display the result after each operation:
    - `+= 5`
    - `-= 3`
    - `*= 2`
    - `/= 4`
    - `%= 3`
 */
import java.util.Scanner;
class Assignment_Operators {
    public static void main(String[] args) {
        int num = 20;
        System.out.println("Initial value: " + num);
        
        num += 5;
        System.out.println("After += 5: " + num);
        
        num -= 3;
        System.out.println("After -= 3: " + num);
        
        num *= 2;
        System.out.println("After *= 2: " + num);
        
        num /= 4;
        System.out.println("After /= 4: " + num);
        
        num %= 3;
        System.out.println("After %= 3: " + num);
    }
}