
import java.util.Scanner;

/**
 * <div class="block">
 *   <strong>Operators</strong><br/>
 *   Program to calculate data<br/>
 *   <img src="../../../../javadoc/resources/P29_Minutes2Hours.png"/>
 * </div>
 */
public class P29_Minutes2Hours {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int num = scanner.nextInt();
        
        int hour = num / 60;
        
        int mins = num % 60;
        
        System.out.println(hour + " hours and " + mins + " minutes");
        
        

        // Read number
        
        // Calculate hours and minutes

        // Print hours and minutes
        
        scanner.close();
    }
}
