//12. **Salary Calculator:** Accept basic salary, house rent allowance (HRA), and dearness allowance (DA). 
// Calculate gross salary.
//  Formula: Gross Salary = Basic Salary + HRA + DA
import java.util.Scanner;
class Salary_Calculation{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your basic salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter house rent allowence(HRA): ");
        double HRA = sc.nextDouble();

        System.out.print("Enter your dearness allowence(DA): ");
        double DA = sc.nextDouble();

        double gross_salary = salary + HRA + DA;
        System.out.print("The gross salary:" + gross_salary);
    }
}