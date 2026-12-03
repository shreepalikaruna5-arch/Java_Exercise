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
        double s_marks;
        System.out.println("Accept marks of only three subjects!");
        for(int i = 1; i<=3; i++){
            System.out.print("Enter the subject" +i+ " marks:");
            s_marks = sc.nextDouble();
        }
        double total_marks ;
        total_marks= total_marks + s_marks;
    }
}