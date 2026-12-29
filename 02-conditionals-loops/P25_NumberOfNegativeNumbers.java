
import java.util.Scanner;

/**
 * <b>Content</b> flow control, while loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P25_NumberOfNegativeNumbers.png">
 */
public class P25_NumberOfNegativeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = 0;
        int num = 0;

        do {

            System.out.println("Give a number:");
            num = scanner.nextInt();

            if (num < 0) {

                count++;
            }

        } while (num != 0);

        System.out.println("Number of negative numbers: " + count);
        
        
    }
}
