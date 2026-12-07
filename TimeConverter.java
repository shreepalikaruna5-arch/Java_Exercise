/**
 * 36. **Minutes to Hours:** Accept total minutes and convert them into hours and remaining minutes without using loops or conditional statements.
 */
import java.util.Scanner;
class TimeConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter total minutes: ");
        int total_minutes = sc.nextInt();
        int hours = total_minutes / 60;
        int remaining_minutes = total_minutes % 60;
        System.out.println("Hours: " + hours);
        System.out.println("Remaining Minutes: " + remaining_minutes);
    }
}