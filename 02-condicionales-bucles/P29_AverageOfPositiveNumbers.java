
import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P29_AverageOfPositiveNumbers.png">
 */
public class P29_AverageOfPositiveNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0;
        int sum = 0;
        double average = 0;
        int num = 0;

        do {
            num = scanner.nextInt();
            
            if ( num > 0) {
                
                count++;
            }
            
            if(num > 0) {
                
                sum += num; 
            }
            
            average = (double) sum / count;
            

        } while (num != 0);

        if(sum == 0) {
                
            System.out.println("Cannot calculate the average");
            
        }else {
            
            System.out.println("Average of the numbers: " + average);
        }
        
        
    }
}
