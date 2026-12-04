/**
 * 27. **Exam Result Calculator**

    Accept marks in three subjects. 
    Calculate total and average marks.
    Also display whether the student has scored above 40 in every subject using logical operators.
 */
import java.util.Scanner;
class Exam_Result_Calculator{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Accept marks of only three subjects!");
        System.out.print("Enter the subject marks:");
        double s_1 = sc.nextDouble();
        System.out.print("Enter the subject marks:");
        double s_2 = sc.nextDouble();
        System.out.print("Enter the subject marks:");
        double s_3 = sc.nextDouble();
        total_marks = s_1 + s_2 + s_3;
        System.out.println("Total marks:" + total_marks);
        
    }
}
