//11. **Student Marks:** Accept marks in five subjects. Calculate and display:
 //   - Total marks
 // - Average marks
 //  // - Percentage
 import java.util.Scanner;
class Student_Marks{
    public static void main(String[] args){
         double total = 0;
        Scanner sn = new Scanner(System.in);

        for(int i = 1; i<=5; i++){
            System.out.print("Enter the subjects " + i +":");
            double marks = sn.nextDouble();
            total = total + marks;
        }
        double Average = total/5;
        double Percentage = (total/500)*100;
        System.out.println("Total Marks:" + total);
        System.out.println("Average:" + Average);
        System.out.println("Percentage:" + Percentage );
    }
}