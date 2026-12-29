
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P28_TenDigits.png"/>
 * </div>
 */
public class P28_TenDigits {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int num = scanner.nextInt();
        
        int div = num / 10;
        
        int tens = div % 10;
        
        System.out.println(tens);

        // Read number
        
        // Calculate ten digit using remainder operator

        // Print ten digits of number
        
        scanner.close();
    }
}
