
import java.util.Scanner;

/**
 * <b>Content</b> flow control, for loops
 * <hr/>
 * <br/>
 * <img src="../../../../javadoc/resources/P35_Factorial.png">
 */
public class P35_Factorial {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give a number: ");
        int num = scanner.nextInt();
        int factorial = 1;
        
        
            
        for(int i = 1; i <= num; i++) {
            
           factorial = factorial * i;
            
        }
        
        
        System.out.println("Factorial: " + factorial);

        
    }
}
