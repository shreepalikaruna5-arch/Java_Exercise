//10. **Area of a Circle:** Ask the user to enter the radius and calculate the area of the circle.
import java.util.Scanner;
class Circle{
    public static void main(String[] args){
        Scanner sn = new Scanner (System.in);

        System.out.print("Enter the number: ");
        double r = sn.nextDouble();

        double area = 3.14*r*r;
        System.out.println("Area of circle is "+ area);
    }
}