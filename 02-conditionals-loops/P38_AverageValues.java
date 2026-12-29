
import java.util.Scanner;
import java.util.Locale;

/**
 * <b>Content</b> flow control, for nested loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P38_AverageValues.png">
 */
public class P38_AverageValues {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int students = 3;
        int subjects = 4;
        double grade = 0;
        double sumGrade = 0;
        double average = 0;
        
        
        for(int i = 1; i <= students; i++){
            
            sumGrade = 0;
            
            for(int j = 1; j <= subjects; j++) {
                
                System.out.println("Enter grade for Student " + i + ", Subject " + j + ":");
                grade = scanner.nextDouble();
                sumGrade += grade;
            }
            
            average = (double) sumGrade / subjects;
            
            System.out.printf(Locale.GERMANY, "Student %d average: %.2f\n", i, average);
        }
        
        

        

        // format output
        // System.out.printf("Student %d average: %.2f\n\n", student, average);
    }
}