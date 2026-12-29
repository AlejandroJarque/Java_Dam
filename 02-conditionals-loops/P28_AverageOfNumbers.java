
import java.util.Scanner;

/**
 * <b>Content</b> flow control, do while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P28_AverageOfNumbers.png">
 */
public class P28_AverageOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0;
        int sum = 0;
        double average = 0;
        int num = 0;

        do {

            System.out.println("Give a number:");
            num = scanner.nextInt();
            
            if (num != 0) {
                
                count++;
            }
            
            sum += num;
            
            average = (double) sum / count;
            

        } while (num != 0);

        if(sum == 0) {
                
            System.out.println("Average of the numbers: 0.0");
            
        }else {
            
            System.out.println("Average of the numbers: " + average);
        }
        

        
    }
}
