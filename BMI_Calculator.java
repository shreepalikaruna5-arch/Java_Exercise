/**
 * 29. **BMI Calculator**
    Accept weight in kilograms and height in meters. Calculate BMI.
    Formula:
    \\[\
    BMI = \frac{Weight}{Height \times Height}\
    \\]
 */
import java.util.Scanner;
class BMI_Calculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the weight in kg: ");
        double weight = sc.nextDouble();
        System.out.print("Enter the height in maters: ");
        double height = sc.nextDouble();
        double BMI = weight / (height * height);
        System.out.println("BMI: " + BMI);
    }
}