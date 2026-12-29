
import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P26_SumOfNumbers.png">
 */
public class P26_SumOfNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sum = 0;
        int num = 0;

        do {

            System.out.println("Give a number:");
            num = scanner.nextInt();
            
            sum += num;
            

        } while (num != 0);

        System.out.println("Sum of the numbers: " + sum);
        
        
    }
}
