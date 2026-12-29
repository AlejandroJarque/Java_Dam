
import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P31_CountingToHundred.png">
 */
public class P31_CountingToHundred {

    public static void main(String[] args) {
    	Scanner scanner = new Scanner(System.in);

        int num = scanner.nextInt();
        
        for (int i = num; i < 100 + 1; i++) {
            
            System.out.println(i);
        }

    }
}
