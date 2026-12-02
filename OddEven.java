//16. **Even or Odd:** Accept an integer and determine whether it is even or odd using the modulus operator.
import java.util.Scanner;
class OddEven{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();
        if(n % 2 == 0){
            System.out.println(n + " is even.");
        } else {
            System.out.println(n + " is odd.");
        }
    }
}