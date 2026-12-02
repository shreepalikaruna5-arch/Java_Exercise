//16. **Even or Odd:** Accept an integer and determine whether it is even or odd using the modulus operator.
import java.util.Scanner;
class OddEven{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num = sc.nextInt();
        if(num % 2 == 0){
            System.out.println(num + " is even.");
        } else {
            System.out.println(num + " is odd.");
        }
    }
}