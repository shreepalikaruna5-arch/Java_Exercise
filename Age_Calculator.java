//14. **Age Calculator:** Accept the user's birth year and current year. Calculate their approximate age.
import java.util.Scanner;
class Age_Calculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your birth year: ");
        int birth_year = sc.nextInt();

        System.out.print("Enter the current year: ");
        int current_year = sc.nextInt();

        int approximate_age = current_year - birth_year;
        System.out.print("The approximate age is " + approximate_age);
    }
}