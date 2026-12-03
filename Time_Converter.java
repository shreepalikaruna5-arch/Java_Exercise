//24. **Time Converter**

//    Accept time in seconds and convert it into hours, minutes, and remaining seconds.
import java.util.Scanner;
class Time_Converter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter time in seconds: ");
        int totalSeconds = sc.nextInt();

        int hours = totalSeconds / 3600;
        int minutes = (totalSeconds % 3600) / 60;
        int seconds = totalSeconds % 60;
        System.out.println("Time: " + hours + " hours, " + minutes + " minutes, " + seconds + " seconds");
    }
}