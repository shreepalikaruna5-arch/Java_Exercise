//13. **Distance Converter:** Accept distance in kilometers and convert it into meters and centimeters.
import java.util.Scanner;
class Distance_Converter{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the kilometers: ");
        double Km = sc.nextDouble();

        double  M = Km * 1000;
        double CM = Km *10000;
        System.out.print("The KM in M:" + M);
        System.out.print("\nThe KM in CM:" + CM);

    }
}