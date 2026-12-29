
import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops <hr/><br/>
 * <img src="../../../../javadoc/resources/P30_Counting.png">
 */
public class P30_Counting {

    public static void main(String[] args) {
    	Scanner scanner = new Scanner(System.in);
        
        int num = scanner.nextInt();
        
        for (int i = 0; i < num + 1; i++) {
            
            System.out.println(i);
        }
        
        
    }
}
