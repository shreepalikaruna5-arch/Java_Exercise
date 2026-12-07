/**
 * 28. **Gross and Net Salary**
    Accept basic salary. Calculate:
    - HRA = 20% of basic salary
    - DA = 15% of basic salary
    - Tax = 10% of basic salary
    - Gross salary
    - Net salary
 */
import java.util.Scanner;
class Gross_Net_Salary{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the basic salary:");
        double salary = sc.nextDouble();
        double HRA = 0.20 * salary;
        double DA = 0.15 * salary;
        double Tax = 0.01 * salary;
        System.out.println("HRA: " + HRA);
        System.out.println("DA: " + DA);
        System.out.println("Tax: " + Tax);
        double Gross_salary = salary + HRA + DA + Tax;
        System.out.println("Gross salary: " + Gross_salary);
        double Net_salary = Gross_salary - Tax;
        System.out.print("Net salary: " + Net_salary);
    }
}
