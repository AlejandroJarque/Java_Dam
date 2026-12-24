
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Type conversions</strong><br/>
 *   Program to calculate data with Math methods<br/>
 *   <img src="../../../../javadoc/resources/P27_NumberPow.png"/>
 * </div>
 */
public class P27_NumberPow {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int num = scanner.nextInt();
        
        double result1 = Math.pow(num, 2);
        double result2 = Math.pow(num, 3);
        double result3 = Math.pow(num, 4);
        
        System.out.println((int)result1 + "\n" + (int)result2 + "\n" + (int)result3);
        

        // Read number
                
        // Calculate pows using double format        

        // Print result of three pows as integer
                
        scanner.close();
    }
}
