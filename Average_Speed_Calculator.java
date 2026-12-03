/**
 * 26. **Average Speed Calculator**

    Accept distance in kilometers and time in hours. Calculate average speed in km/hr.

    Formula: Speed = Distance / Time
 */

import java.util.Scanner;
class Average_Speed_Calculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the distance in kilometers: ");
        double distance = sc.nextDouble();

        System.out.print("Enter time in hours: ");
        double time = sc.nextDouble();

        double speed = distance / time;
        System.out.println("The average speed is " + speed+"km/hr");
    }
}