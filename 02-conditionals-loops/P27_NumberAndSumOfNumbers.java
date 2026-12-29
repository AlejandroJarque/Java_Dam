
import java.util.Scanner;

/**
 * <b>Content</b> flow control, do while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P27_NumberAndSumOfNumbers.png">
 */
public class P27_NumberAndSumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0;
        int sum = 0;
        int num = 0;

        do {

            System.out.println("Give a number:");
            num = scanner.nextInt();
            
            sum += num;
            
            if(num != 0) {
                
                count ++;
            }
            

        } while (num != 0);

        System.out.println("Number of numbers: " + count);
        System.out.println("Sum of the numbers: " + sum);
        
    }
}
